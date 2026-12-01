package com.nauty.p3d.glass;

import android.content.Context;
import android.content.SharedPreferences;

import java.io.File;
import java.util.Map;

/**
 * The lens phase per video / photo (v1.5.4): each one opens with the phase it was last
 * watched with. Keyed like Recents (file:path, usb:docId). Its own prefs file, so the film
 * settings ("stereo") are untouched by it.
 *
 * Moved files: a value is also kept under the file's name and size, so a file
 * moved to another folder (e.g. Download -> Download/3D Screenshot) finds its phase again.
 * Values saved before that have only the old path: a file whose name matches exactly one
 * such path that no longer exists takes that value (and keeps it under its new key).
 */
final class ItemPhase {
    private ItemPhase() { }

    private static final String V = "|v";
    private static final String FILE = "file:";

    private static SharedPreferences prefs(Context c) {
        return c.getApplicationContext().getSharedPreferences("item_phase", Context.MODE_PRIVATE);
    }

    /** NaN if this item has none. */
    static float get(Context c, String key) {
        return read(c, key, "");
    }

    static void put(Context c, String key, float phase) {
        write(c, key, "", phase);
    }

    /** 상하 for this item; NaN if none. */
    static float getV(Context c, String key) {
        return read(c, key, V);
    }

    static void putV(Context c, String key, float v) {
        write(c, key, V, v);
    }

    // ------------------------------------------------------------------

    private static float read(Context c, String key, String suffix) {
        if (key == null) return Float.NaN;
        SharedPreferences p = prefs(c);
        float v = p.getFloat(key + suffix, Float.NaN);
        if (!Float.isNaN(v)) return v;
        String alias = alias(key);
        if (alias != null) v = p.getFloat(alias + suffix, Float.NaN);
        if (Float.isNaN(v)) v = movedFrom(p, key, suffix);
        if (!Float.isNaN(v)) write(c, key, suffix, v);   // keep it under this path from now on
        return v;
    }

    private static void write(Context c, String key, String suffix, float v) {
        if (key == null) return;
        SharedPreferences.Editor e = prefs(c).edit().putFloat(key + suffix, v);
        String alias = alias(key);
        if (alias != null) e.putFloat(alias + suffix, v);
        e.apply();
    }

    /** "name:<file name>|<size>" for a device file; null if unknown (USB, size unreadable). */
    private static String alias(String key) {
        if (!key.startsWith(FILE)) return null;
        File f = new File(key.substring(FILE.length()));
        long size = f.length();
        return size > 0 ? "name:" + f.getName() + "|" + size : null;
    }

    /** A value saved under an old path of this file (before name+size keys existed). */
    private static float movedFrom(SharedPreferences p, String key, String suffix) {
        if (!key.startsWith(FILE)) return Float.NaN;
        String name = new File(key.substring(FILE.length())).getName();
        String found = null;
        for (Map.Entry<String, ?> en : p.getAll().entrySet()) {
            String k = en.getKey();
            if (!k.startsWith(FILE) || !k.endsWith(suffix) || !(en.getValue() instanceof Float)) continue;
            String path = k.substring(FILE.length(), k.length() - suffix.length());
            if (suffix.isEmpty() && path.endsWith(V)) continue;
            if (!new File(path).getName().equals(name) || new File(path).exists()) continue;
            if (found != null) return Float.NaN;   // two old files with this name: can't tell
            found = k;
        }
        return found != null ? p.getFloat(found, Float.NaN) : Float.NaN;
    }
}
