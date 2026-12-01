package com.nauty.p3d.glass;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 자동 기울기 (v1.5.4): the lens phase follows the tilt of the eye line against the screen,
 * whether the head tilts or the phone turns like a steering wheel. 3D on this film broke
 * within 2-3 degrees of such a tilt; the camera sees the line between the irises, and the phase
 * moves -0.018 of a period per degree of it, centred on -0.6 degrees and capped at 8 degrees
 * from there. Measured on an S25 Ultra with the SpatialGlass film.
 */
final class AutoTilt {
    private AutoTilt() { }

    static final float SLOPE = -0.018f;
    static final float CENTER_DEG = -0.6f;
    static final float RANGE_DEG = 8f;

    private static SharedPreferences prefs;
    /** Read by the weaver on every draw. */
    static volatile boolean on = true;

    static synchronized void init(Context c) {
        if (prefs != null) return;
        prefs = c.getApplicationContext().getSharedPreferences("auto_tilt", Context.MODE_PRIVATE);
        on = prefs.getBoolean("on", true);
    }

    static void setOn(Context c, boolean v) {
        init(c);
        on = v;
        prefs.edit().putBoolean("on", v).apply();
    }

    /** The 자동 button's buttons shown in the 3D tune bar (folded at first; the last state is kept). */
    static boolean menuOpen(Context c) {
        init(c);
        return prefs.getBoolean("menu", false);
    }

    static void setMenuOpen(Context c, boolean open) {
        init(c);
        prefs.edit().putBoolean("menu", open).apply();
    }

    /** Phase to add for the eye line's tilt now; 0 when off or the eyes are not seen. */
    static float offset(EyeTracker.State e) {
        if (!on || e == null || !e.valid || Float.isNaN(e.rollDeg)) return 0f;
        float d = Math.max(-RANGE_DEG, Math.min(RANGE_DEG, e.rollDeg - CENTER_DEG));
        return SLOPE * d;
    }
}
