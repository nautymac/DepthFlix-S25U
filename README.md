# DepthFlix — S25 Ultra

**3D video and photo player for the Galaxy S25 Ultra with a SpatialGlass 3D film**
**갤럭시 S25 Ultra + SpatialGlass 3D 필름용 3D 영상·사진 플레이어**

*[한국어](#한국어) · [English](#english)*

---

## 한국어

Leia 태블릿용 [DepthFlix](https://github.com/nautymac/DepthFlix)를 **갤럭시 S25 Ultra + SpatialGlass 3D 필름**에 맞춘 버전입니다. 안경 없이 폰에서 3D로 봅니다.

- SBS·TB 3D 영상과 사진을 그대로 봅니다.
- 일반 2D 영상과 사진도 입체감을 더해 3D로 봅니다.
- 유튜브처럼 **다른 앱에 뜬 화면**도 그 자리에서 3D로 봅니다(화면 3D).

이 필름은 **렌즈일 뿐**이고 폰에는 3D 엔진이 없습니다. 그래서 앱이 두 가지를 직접 합니다. 모두 폰 안에서만 처리하고, 카메라 영상이나 사진을 밖으로 보내지 않습니다.

- **위빙**: 두 눈 그림을 화소마다 필름 렌즈에 맞춰 섞습니다. 빨강·초록·파랑마다 따로 측정한 섞기 곡선을 씁니다.
- **눈 추적**: 앞카메라로 두 눈의 홍채를 초당 약 60번 찾습니다. 눈과의 거리와 두 눈을 잇는 선의 기울기를 읽어 위빙을 맞춥니다(자동 기울기).

### 빠른 설정의 3D 타일

화면 위를 끌어내리면 나오는 빠른 설정 창에 **3D** 타일을 넣어 두면, 유튜브 같은 앱을 보다가 DepthFlix를 열지 않고도 그 화면을 바로 3D로 볼 수 있습니다.

![빠른 설정의 3D 타일](docs/images/screen3d-tile.png)

- **누르면** 화면 3D가 시작됩니다. 화면 공유 창에서 **"앱 하나 공유"**로 두고 3D로 볼 앱을 고릅니다. 자세한 순서는 아래 [사용법 4](#사용법)에 있습니다.
- **켜져 있을 때 누르면** 화면 3D가 끝납니다. 켜져 있는 동안에는 타일이 켜진 색으로 보입니다.
- **타일 넣는 법**: DepthFlix를 설치해도 타일이 저절로 생기지는 않습니다. 안드로이드는 앱이 타일을 스스로 넣지 못하게 하기 때문입니다. 아래 둘 중 하나로 직접 넣습니다.
  - DepthFlix를 처음 열 때 뜨는 타일 추가 창에서 **추가**를 누릅니다.
  - 빠른 설정 창의 **편집**(연필 모양) 화면에서 **DepthFlix › 3D**를 찾아 끌어다 놓습니다.

![빠른 설정 편집 화면에 있는 DepthFlix의 3D 타일](docs/images/screen3d-tile-add.png)

### v1.5.8에서 바뀐 것

- **위상 막대가 화면 밖으로 나가던 것 고침**: v1.5.6~v1.5.7에서 **3D 조절**로 연 위상 막대가 화면 왼쪽 밖으로 나가 "위상"이 "상"으로 잘려 보였습니다. 이제 막대가 화면 안에 머뭅니다.

### v1.5.7에서 바뀐 것

- **위상 막대가 0.99 → 1에서 튀지 않음**: 3D 조절의 위상 막대가 열릴 때 지금 값이 **가운데**에 오고 양쪽으로 반 바퀴씩 움직입니다. 0.99에서 **+**를 눌러도 막대가 처음으로 돌아가지 않고 1.00, 1.01로 이어집니다(위상은 한 바퀴 돌면 같은 값이라 그림도 그대로 이어집니다).
- **설정 패널 막대마다 −/+**: 수렴 보정(1 px), 깊이(0.01), 자막 크기·위치·깊이 막대 양옆에 **−/+**가 생겼습니다. 한 번 누르면 한 칸, 누르고 있으면 계속 움직입니다. 깊이는 이름 옆에 지금 값이 나옵니다.
- **수렴: 소스 그대로 (0)**: **수렴 자동** 버튼을 이 버튼으로 바꿨습니다. 수렴 자동은 일부 영상(.webm 등)에서 화면을 뜨지 못해 "시차를 못 쟀다"만 나왔습니다. 수렴 보정값은 영상·사진마다 따로 기억합니다.
- **화면 비 미세조정 막대 뺌**: **화면 비** 버튼(자동 → 확대해서 채우기 → 16:9 …)은 그대로입니다.

### v1.5.6에서 바뀐 것

- **3D 버튼이 아래 재생바로**: 그림 오른쪽 위에 떠 있던 **자동 › · 3D 조절** 버튼이 화면을 눌러 나오는 **아래 재생바**로 옮겨졌습니다. 이제 그림 위에는 버튼이 없습니다.
  - **3D 조절**을 누르면 **위상**만, 새 **밝기** 버튼을 누르면 **밝기·대비**만 그 버튼 **바로 위**에 열립니다.
  - **추적** 줄은 빠졌습니다(v1.5.4부터 위빙이 머리 위치를 따라가지 않아 바꿔도 달라지는 것이 없었습니다). 저장된 값은 그대로입니다.
  - 재생바와 설정 패널의 버튼을 같은 크기·같은 모양으로 정리했고, 설정 패널 버튼 사이의 빈 공간을 줄였습니다.
- **AI 깊이 뺌**: AI 깊이(2D→3D)와 화면 3D의 **AI 3D**를 뺐습니다. 설치 파일이 약 195MB에서 약 44MB로 줄었습니다. 2D 영상·사진은 예전처럼 기울기 방식으로 3D가 됩니다(세기는 ⚙ 설정 › **깊이**).
- **폴더마다 마지막으로 본 것**: 폴더를 열면 그 폴더에서 마지막으로 본 사진에 **◀ 마지막으로 본 사진**, 영상에 **◀ 마지막으로 본 영상**이 붙고, 목록이 그 근처로 내려가 있습니다. USB 폴더도 같습니다.
- **화면 3D**:
  - **원본**은 **16:9**(양옆 띠가 있는 보통 유튜브 영상, 2560×1440)와 **Full SBS**(위아래 띠가 있는 32:9 영상, 3120×877) 두 가지만 오갑니다. 예전 **전체**(3120×1440)는 위아래 띠까지 그림으로 잡아 Full SBS가 납작하게 나왔습니다.
  - **위상**은 화면 3D만 따로 기억합니다. 화면 3D에서 바꿔도 플레이어의 위상은 그대로입니다. 위상 막대는 지금 값이 **가운데**에 오고 양쪽으로 반 바퀴씩 움직입니다(0과 1 근처에서 막대 끝에 막히지 않음).
  - **좌우 바꾸기** 버튼이 생겼습니다(눈 순서가 반대인 영상용).
  - 메뉴가 좁아지고, 오른쪽 끝의 뒤로가기·홈 버튼을 피해 그 왼쪽에 열립니다. 밝기·대비·위상 막대가 메뉴 폭을 다 써서 길어졌습니다.
- **재생바는 톡 누를 때만**: 사진을 밀어서 넘기다 덜 민 것도 누르기로 잡혀 재생바가 자꾸 뜨던 것을 고쳤습니다.
- **영상·사진마다 위상**: 위상을 바꿨다가 처음 값으로 되돌린 것도 그 파일에 기억합니다(예전에는 빠졌습니다).

### v1.5.5에서 바뀐 것

- **사진 이름 알림 없앰**: ◀◀ ▶▶로 사진을 넘길 때마다 메뉴 위에 "몇 번째 / 파일 이름" 알림이 떠서 그림을 가렸습니다. 이제 알림은 뜨지 않습니다. 몇 번째 사진인지는 재생바에, 파일 이름은 재생바의 **설정 버튼 오른쪽**에 한 줄로 나옵니다(길면 끝을 줄임).

### v1.5.4에서 바뀐 것

- **자동 기울기 (새 기능)**: 폰을 핸들처럼 좌우로 2~3°만 돌리거나 고개를 기울여도 3D가 깨지던 것을 줄였습니다. 앞카메라가 두 눈을 잇는 선의 기울기를 읽어, 그만큼 위상을 저절로 옮깁니다. **처음부터 켜져 있습니다.**
  - 재생 중 오른쪽 위 **3D 조절** 왼쪽의 **자동 ›** 버튼을 누르면 **자동 기울기 켬/끔** 버튼이 나오고, 한 번 더 누르면 숨겨집니다. 보이는지 숨겼는지는 기억합니다.
- **위빙 고정**: 이제 위빙이 머리의 좌우·위아래 위치를 따라 움직이지 않습니다. 따라 움직일 때보다 3D가 더 안정적이었습니다. 그래서 3D 조절 바에서 **추적** 줄이 빠졌습니다. 거리 보정과 자동 기울기에는 계속 카메라를 씁니다.
- **영상·사진마다 위상 기억**: 영상이나 사진을 보다가 위상을 바꾸면 그 파일에 기억해 두고, 다음에 열 때 그 위상으로 엽니다. 파일을 다른 폴더로 **옮겨도** 이름과 크기가 같으면 같은 위상을 씁니다.
- **AI 깊이는 처음에 꺼져 있습니다.** 재생바의 **AI 깊이 꺼짐** 버튼으로 켭니다.

### v1.5.3에서 바뀐 것

- **USB 처음 열기**: USB를 처음 누르면 안드로이드의 허락 화면(폴더 선택)이 설명 없이 열려 다른 파일 앱처럼 보였습니다. 이제 무엇을 누르면 되는지("이 폴더 사용" → "허용") 먼저 알려 줍니다. 한 번 허락하면 다음부터는 USB를 누르면 DepthFlix 안에서 바로 열립니다.
- USB를 보는 동안 경로 줄 끝에도 "USB를 한 번 더 누르면 해제"가 나옵니다.

### v1.5.2에서 바뀐 것

- **이어보기**: 목록 맨 위에 마지막으로 본 영상·사진이 한 줄로 나옵니다. 누르면 보던 자리에서 이어지고, 보고 나오면 그 파일이 있던 폴더로 갑니다. 영상 목록에는 어디까지 봤는지(`▸ 42:10 / 1:58:00`, 다 봤으면 `✓`)도 나옵니다.
- **USB 해제**: USB를 보는 중에 **USB** 버튼을 한 번 더 누르면 내 파일의 그 USB 화면이 열려, 바로 마운트 해제를 할 수 있습니다. 사용법은 아래 [5. USB 빼기](#사용법)에 있습니다.
- **같은 이름의 영상**: 다른 폴더에 있는 같은 이름의 영상끼리 본 위치가 섞이던 것과, 영상을 열자마자 닫으면 본 위치가 지워질 수 있던 것을 고쳤습니다.
- 3D 조절 바의 값 글자 칸을 넓혔습니다(영문에서 "Contrast 1.15"가 두 줄로 접히던 것).

### v1.5.1에서 바뀐 것

- **3D 조절 바가 항상 스스로 닫힙니다.** 예전에는 위상을 바꿨을 때만 닫혀서, 밝기나 대비만 바꾸면 계속 떠 있었습니다. 이제 어떤 값을 바꾸든 손을 떼고 1.5초 뒤 닫히고, 열어 두기만 해도 5초 뒤 닫힙니다.
- **3D 조절 바의 순서**가 위에서부터 밝기 · 대비 · 추적 · 위상으로 바뀌었습니다. 화면 3D 메뉴와 같은 순서입니다.
- 화면 3D 메뉴의 값 글자 칸을 넓혔습니다(영문에서 "Contrast 0.99"가 두 줄로 접히던 것).

### v1.5.0에서 바뀐 것

- **화면 3D (새 기능)**: 유튜브 같은 **다른 앱에 뜬 SBS 영상을 그 자리에서 3D로** 봅니다. 영상을 내려받거나 DepthFlix로 보낼 필요가 없습니다. 일반 2D 화면도 **AI 3D**로 볼 수 있습니다. 사용법은 아래 [4. 다른 앱 화면을 3D로](#사용법)에 있습니다.
  - 빠른 설정의 **3D 타일**이나 목록 화면의 **화면 3D** 버튼으로 켭니다.
  - 3D로 보는 중에 화면을 오른쪽에서 왼쪽으로 밀면 메뉴가 나옵니다: 방식(SBS 3D / AI 3D) · 원본 · 화면 비 · 밝기 · 대비 · 위상 · 3D 끄기.
  - S25 Ultra에서 캡처와 그리기 모두 초당 120프레임으로 측정됐습니다.
- **3D 맞추기 버튼은 가로 화면에서만 보입니다.** 줄 맞추기는 처음 한 번만 하면 되고 어차피 가로로 들고 하는 도구라, 세로 화면의 버튼 줄에서는 뺐습니다. 폰을 가로로 돌리면 나타납니다.

### v1.4.3에서 바뀐 것

- **사진을 밀어서 넘기기**: 사진을 보다가 화면을 왼쪽으로 밀면 다음 사진, 오른쪽으로 밀면 이전 사진입니다. 밀어서 넘길 때는 파일 이름 알림이 뜨지 않아 그림만 이어서 볼 수 있습니다. ◀◀ ▶▶ 버튼은 예전처럼 이름을 보여 줍니다.

### v1.4.2에서 바뀐 것

- **거리에 따른 3D 보정**: 가까이 보거나 멀리 볼 때 화면 양쪽 끝의 3D가 어긋나던 것을 고쳤습니다. 화면 가운데뿐 아니라 가장자리까지 고르게 맞습니다.
  - S25 Ultra를 거울 앞에 세우고 앞카메라로 28~43 cm 거리에서 직접 재서 구한 값입니다. 43 cm에서 화면 좌우의 위상 차이가 0.22주기에서 0.01주기로 줄었습니다.
  - 업데이트 후 화면 끝이 전보다 어긋나 보이면 **3D 맞추기 › 가로·세로 줄 맞추기**를 한 번 다시 해 주세요.
- **처음 값으로**: 누르면 먼저 묻고, 바로 다음 창에서 **되돌리기**도 할 수 있습니다.

### v1.4.0에서 바뀐 것

- **AI 깊이로 2D→3D**: 2D 영상·사진의 입체감을 AI가 만듭니다. 화면 전체가 비스듬히 기울던 예전 방식과 달리, 사람과 물체가 실제 거리대로 앞뒤로 나뉩니다.
  - 물체 가장자리에 실 같은 선이 생기지 않게 다듬었습니다.
  - 장면이 바뀌면 깊이를 바로 새로 잡습니다.
- **사진**:
  - 세로 사진과 캡처 화면이 위아래(TB) 3D로 잘못 판정되던 문제를 고쳤습니다.
  - 카메라로 세로로 찍은 사진(HEIC 포함)이 옆으로 눕지 않고 똑바로 나옵니다.
- **화면 비 "확대해서 채우기"**: 영상 비율 그대로 화면을 꽉 채웁니다. 넘치는 위아래만 잘립니다. 영상마다 따로 기억합니다.
- **재생바**: 화면 맨 아래에 붙습니다.
- **3D 맞추기에서도 밝기·대비**: 3D 맞추기 화면 오른쪽 위에 플레이어와 같은 **3D 조절** 바가 있습니다.
- **유튜브 공유**: 목록이 "사진 보기"에 있어도 공유한 유튜브 링크(실시간 방송 포함)가 영상으로 재생됩니다.
- **3D 조절 바**: 위상을 바꾸고 손을 떼면 1.5초 뒤 저절로 닫힙니다.

### 기능

**3D 보기**

| 기능 | 설명 |
|---|---|
| **화면 3D** | 유튜브 등 **다른 앱의 화면**에 뜬 SBS 영상을 3D로 봅니다. 빠른 설정의 **3D** 타일이나 목록의 **화면 3D** 버튼으로 켭니다. 타일은 **어느 화면에서나** 끌어내려 누를 수 있어, 보던 앱을 떠나지 않고 3D를 켭니다. 폰 화면 해상도가 3120×1440(WQHD+)이고 앱이 화면 전체를 채울 때만 됩니다. |
| **자동 판별** | SBS·TB(half·full)·2D를 그림의 화소로 판별합니다. 아주 넓은 영상(32:9 등)은 해상도만으로 SBS로 봅니다. 틀리면 설정에서 직접 고르고, **↺ 자동 판별로 되돌리기**로 되돌립니다. |
| **2D → 3D** | 2D 영상·사진은 그림에 앞뒤 기울기를 줘서 입체감을 만듭니다. 세기는 설정의 **깊이** 슬라이더로 조절합니다. |
| **3D ↔ 2D** | ⚙ 설정 › **출력**으로 바꿉니다. 2D일 때는 카메라(눈 추적)도 꺼집니다. 화면을 톡 누르면 아래 재생바가 나오거나 숨습니다. |
| **사진** | 목록 위 **사진 보기**로 바꾸면 폴더별 사진을 3D로 봅니다. 아래 ◀◀ ▶▶로 이전·다음 사진으로 넘깁니다. 화면을 **좌우로 밀어도** 넘어갑니다(왼쪽으로 밀면 다음 사진). 넘길 때 그림 위에 알림이 뜨지 않고, 몇 번째 사진인지와 파일 이름은 아래 재생바(설정 버튼 오른쪽)에 나옵니다. |

**화면**

| 기능 | 설명 |
|---|---|
| **화면 비** | 설정 › **화면 비** 버튼을 누를 때마다 바뀝니다: 자동 → **확대해서 채우기** → 16:9 → 2.40:1 → 1.85:1 → 4:3 → 꽉 채우기(늘리기). 영상마다 따로 기억합니다. |
| **밝기·대비 보정** | 필름 3D는 각 눈에 화소 일부만 가서 어둡습니다. 기본으로 밝기 1.4, 대비 1.15로 올립니다. 3D 조절 바에서 바꿀 수 있습니다. |
| **정중앙 배치** | 카메라 구멍과 상관없이 그림을 화면 정중앙에 같은 여백으로 놓습니다. |

**3D 조절 바** (재생 중 화면을 톡 눌러 나오는 아래 재생바의 **3D 조절 · 밝기**)

| 버튼 | 여는 막대 | 언제 |
|---|---|---|
| **3D 조절** | 위상 | 그림이 겹치거나 앞뒤가 뒤집혀 보일 때. 천천히 움직여 가장 선명한 곳에 둡니다. |
| **밝기** | 밝기 · 대비 | 3D가 어둡거나 흐릴 때. |

막대는 누른 버튼 바로 위에 열립니다. 값은 저장되고, 3D 맞추기 도구와 같은 값을 씁니다. 위상은 영상·사진마다 따로 기억합니다. 재생바의 **자동 ›** 버튼으로 **자동 기울기 켬/끔**을 보이거나 숨깁니다. 값을 바꾸고 손을 떼면 바는 1.5초 뒤, 열어 두기만 하면 5초 뒤 저절로 닫힙니다.

**설정 패널** (재생 중 아래 **⚙ 설정**)

| 항목 | 설명 |
|---|---|
| **소스** | 2D / SBS / TB(half·full)를 직접 고릅니다. 고른 값은 그 파일에 기억됩니다. |
| **출력** | 3D 출력 / 2D 출력. |
| **좌우반전** | 두 눈 그림을 바꿉니다(앞뒤가 뒤집혀 보이는 SBS용). |
| **깊이** | 2D→3D 입체감 세기(값이 이름 옆에 나옵니다). |
| **수렴 보정** | 그림 전체를 화면 앞뒤로 옮깁니다. **−/+**로 1 px씩 맞추고, **소스 그대로 (0)**로 되돌립니다. 영상·사진마다 따로 기억합니다. |
| **자막** | 자막 선택, 크기, 위치(아래에서 올림), 깊이(앞으로 튀어나옴). |
| **오디오 트랙** | 여러 소리 트랙 중 고르기. |
| **파일 삭제** | 보고 있는 파일을 지웁니다(되돌릴 수 없음). |

![설정 패널: 깊이·수렴 보정·자막 막대마다 −/+ (v1.5.7)](docs/images/player-settings.png)

**여는 곳**

| 기능 | 설명 |
|---|---|
| **폰 안의 영상·사진** | 폴더 목록에서 고릅니다. 자주 여는 폴더는 길게 눌러 위로 고정합니다. 보던 위치에서 이어 봅니다. |
| **이어보기** | 목록 맨 위에 마지막으로 본 영상(사진 보기에서는 사진)이 나옵니다. 유튜브·네트워크 재생은 나오지 않습니다. 길게 눌러 지우거나 끕니다. |
| **폴더마다 마지막으로 본 것** | 폴더를 열면 그 폴더에서 마지막으로 본 사진·영상에 **◀ 마지막으로 본 사진/영상**이 붙고, 목록이 그 근처로 내려가 있습니다. |
| **USB 드라이브** | 목록 위 **USB**. 처음 한 번 드라이브를 허락하면 폴더·영상·사진을 바로 둘러봅니다. 길게 누르면 다른 드라이브를 고릅니다. USB를 보는 중에 한 번 더 누르면 해제 화면이 열립니다. |
| **유튜브** | 유튜브 앱에서 **공유 → DepthFlix**, 또는 **URL/스트리밍 열기**에 링크를 붙여 넣습니다. 실시간 방송도 됩니다. 화질과 자막 언어를 고르고, 고른 화질은 다음부터 기본값이 됩니다. |
| **URL · SMB · DLNA** | **URL/스트리밍 열기**에서 스트리밍 주소, 윈도 공유 폴더(SMB), 미디어 서버(DLNA: Plex·Jellyfin 등)를 엽니다. |
| **다른 앱에서** | 갤러리나 파일 앱에서 영상·사진을 "다음으로 열기 → DepthFlix"로 바로 엽니다. |

**자막과 소리**

- 영상 옆의 .srt·.smi 등을 자동으로 붙입니다(USB 포함, 한국어 우선). 없으면 영상 안의 자막을 자동으로 켭니다.
- DTS·AC3 소리도 재생합니다(FFmpeg).

**3D 맞추기 도구** (목록 위 **3D 맞추기**)

- 큰 버튼 하나로 필름 렌즈의 가로·세로 줄을 맞춥니다.
- SBS 사진을 3D로 봅니다. 게임 SBS 스크린샷 6장이 기본으로 들어 있습니다.
- 오른쪽 위 **3D 조절**(위상)과 **밝기**(밝기·대비)로 맞춥니다.

### 사용법

**1. 처음 한 번: 가로·세로 줄 맞추기**

폰을 **가로로** 들면 목록 화면 위에 **3D 맞추기** 버튼이 보입니다(세로 화면에서는 숨겨집니다). 누르면 2D 화면에 안내가 뜹니다. 기본 사진이 들어 있어 바로 3D를 볼 수 있습니다(길게 눌러 ◀ ▶로 넘기기).

![목록 화면의 3D 맞추기 버튼](docs/images/list-buttons.png)

![3D 맞추기 첫 화면: 안내와 줄 맞추기 버튼](docs/images/tool-guide.png)

- 폰을 가로로 들고 **앞카메라가 반드시 왼쪽**에 오게 합니다.
- **왼쪽 위의 초록색 점**(카메라 사용 표시)이 켜져 있어야 합니다. 눈 추적이 동작한다는 뜻입니다.
- 화면에서 30~40 cm 떨어져서 큰 초록 버튼 **가로·세로 줄 맞추기**를 누릅니다.

![줄 맞추기 화면: 아래 막대나 −/+로 조정, 저장](docs/images/tool-lineup-step1.png)

필름을 통해 보이는 빨간 줄무늬가 가운데 선과 **나란해질 때까지** 아래 막대나 −/+로 조정하고 **저장**을 누릅니다. 1단계(가로)와 2단계(세로)를 차례로 하면 끝나고 바로 3D 화면이 됩니다.

![1단계 가로: 굵은 줄무늬를 가운데 가로선과 나란하게](docs/images/lineup-1-horizontal.png)

![2단계 세로: 가는 줄을 가운데 세로선과 나란하게](docs/images/lineup-2-vertical.png)

3D 맞추기 화면에서는 **한 손가락으로 꾹(1초) 누르면** 아래에 메뉴가 나옵니다: 사진 추가 · ◀ 이전 / 다음 ▶ · 가로·세로 줄 맞추기 · 처음 값으로 · 닫기.

![한 손가락으로 꾹 누르면 나오는 메뉴](docs/images/tool-menu.png)

**2. 보기**

- 목록에서 영상이나 사진을 고르면 3D로 열립니다. 위의 **사진 보기 / 영상 보기**로 목록을 바꿉니다.
- **이어보기**: 목록 맨 위의 `▶ 이어보기` 줄을 누르면 마지막으로 보던 자리에서 이어집니다. 사진은 그 폴더의 그 장에서 열립니다. 보고 나오면 그 파일이 있던 폴더로 갑니다.

  ![목록 맨 위의 이어보기 줄 (사진 보기)](docs/images/continue-row.png)

  - 마지막으로 본 것이 빼 둔 USB에 있으면 "USB 연결 필요"로 나오고, 폰에서 마지막으로 보던 것도 함께 나옵니다.
  - 줄을 길게 누르면 지우거나 끌 수 있습니다. 다시 켜는 것은 재생 화면의 ⚙ 설정에 있습니다.
- 화면을 톡 누르면 아래 재생바가 나옵니다: 목록 · ◀◀ ❚❚ ▶▶ · 재생 위치 · 자동 › · 밝기 · 3D 조절 · ⚙ 설정. 다시 누르면 숨습니다.
- 폴더를 열면 그 폴더에서 마지막으로 본 사진·영상에 **◀** 표시가 붙어 있습니다.
- 16:9 영상을 화면에 꽉 채우려면 ⚙ 설정 › **화면 비**를 "확대해서 채우기"로 바꿉니다.

**3. 보면서 맞추기: 3D 조절**

재생바의 **3D 조절**을 누르면 그 위에 위상 막대가, **밝기**를 누르면 밝기·대비 막대가 열립니다(위 "3D 조절 바" 표 참고). 엉망이 되면 3D 맞추기 메뉴의 **처음 값으로**를 누릅니다. 한 번 더 묻고, 바로 다음 창에서 **되돌리기**도 할 수 있습니다.

![재생바의 3D 조절을 눌러 연 위상 막대 (v1.5.8)](docs/images/player-3d-tune.png)

**4. 다른 앱 화면을 3D로: 화면 3D**

유튜브 같은 다른 앱에서 SBS 영상을 틀어 놓고, 그 화면을 그대로 3D로 봅니다.

1. **켜기**: 빠른 설정 창의 **3D** 타일을 누르거나, DepthFlix 목록 화면의 **화면 3D** 버튼을 누릅니다.

   ![빠른 설정의 3D 타일](docs/images/screen3d-tile.png)

   ![목록 화면의 화면 3D 버튼 (세로 화면)](docs/images/screen3d-list-button.png)

   - **타일은 어디서나 누를 수 있습니다.** 홈 화면이든 유튜브든 브라우저든 게임이든, 지금 보고 있는 화면에서 위를 끌어내려 **3D** 타일만 누르면 됩니다. DepthFlix를 먼저 열 필요가 없고, 보던 앱을 떠나지도 않습니다.
   - 타일은 DepthFlix를 처음 열 때 추가할지 한 번 묻습니다. 안드로이드는 앱이 타일을 스스로 넣지 못하게 하므로, **추가**를 직접 눌러야 합니다. 나중에 넣으려면 빠른 설정의 편집 화면에서 "3D"를 끌어다 놓습니다.
2. **볼 앱 고르기**: 화면 공유 창이 뜨면 **"앱 하나 공유"** 그대로 두고 **다음**을 누른 뒤, 3D로 볼 앱을 고릅니다.
   - "전체 화면 공유"로는 되지 않습니다. 앱이 그린 3D 화면이 다시 캡처되어 가는 선으로 가득 차기 때문입니다. 그렇게 고르면 앱이 알아채고 다시 묻습니다.
3. **3D 켜기**: 그 앱에서 SBS 영상을 전체 화면으로, 폰은 가로(앞카메라 왼쪽)로 두고 화면의 둥근 **3D** 버튼을 누릅니다.

   ![화면에 떠 있는 3D 버튼](docs/images/screen3d-bubble.png)

   - 버튼은 끌어서 옮길 수 있습니다. 길게 누르면 화면 3D가 끝납니다(타일을 다시 눌러도 끝납니다).
4. **맞추기**: 3D로 보는 중에 화면을 **오른쪽에서 왼쪽으로 밀면** 오른쪽에 메뉴가 나옵니다. 값을 바꾸면 잠시 뒤 스스로 숨습니다.

   ![3D로 보는 중에 연 메뉴 (v1.5.5 화면: 방식 버튼은 빠졌고 좌우 바꾸기가 생겼습니다)](docs/images/screen3d-menu.png)

   | 메뉴 | 하는 일 |
   |---|---|
   | **원본** | 화면의 어느 부분이 SBS 그림인지. 누를 때마다 **16:9**(양옆에 띠가 있는 보통 영상, 2560×1440)와 **Full SBS**(위아래에 띠가 있는 32:9 영상, 3120×877)가 바뀝니다. |
   | **화면 비** | 플레이어와 같습니다: 자동 → 확대해서 채우기 → 16:9 → 2.40:1 → 1.85:1 → 4:3. |
   | **밝기 · 대비** | 슬라이더로 맞춥니다. 플레이어와 같은 값입니다. |
   | **위상** | 화면 3D만 따로 기억합니다. 막대 가운데가 지금 값이고, 양쪽으로 반 바퀴씩 움직입니다. |
   | **좌우 바꾸기** | 두 눈 그림을 바꿉니다(눈 순서가 반대인 영상용). |
   | **3D 끄기** | 3D를 끄고 원래 화면으로 돌아갑니다. |

알아 둘 점:

- **폰 화면 해상도가 3120×1440(WQHD+)**이어야 합니다(설정 › 디스플레이 › 화면 해상도). 필름의 무늬를 화소 하나하나에 맞춰 그리기 때문에 다른 해상도에서는 켜지지 않습니다.
- 보는 앱이 **화면 전체**를 채워야 합니다. 분할 화면이나 팝업 창에서는 켜지지 않습니다.
- 3D로 보는 동안에는 화면을 눌러도 아래 앱이 반응하지 않습니다. 앱을 조작하려면 메뉴의 **3D 끄기**를 누르고, 다시 3D 버튼으로 켭니다.
- 넷플릭스처럼 화면 캡처를 막는 앱의 영상은 볼 수 없습니다.
- 유튜브에서 16:9 영상을 그냥 틀면 양옆에 띠가 생깁니다. **원본: 16:9**로 봅니다. 아주 넓은 Full SBS(32:9) 영상은 위아래에 띠가 생기니 **원본: Full SBS**로 봅니다.

**5. USB 빼기**

1. USB를 보는 동안에는 **USB** 버튼 아래에 작게 "한 번 더: 해제"가 나옵니다. 한 번 더 누릅니다.
2. 내 파일에서 그 USB 화면이 열립니다. 오른쪽 위 **⋮ › 마운트 해제**를 누릅니다. 바로 아래의 **포맷**은 USB를 모두 지우는 메뉴이니 누르지 마세요.

   ![내 파일의 USB 화면: ⋮ 메뉴의 마운트 해제](docs/images/usb-unmount.png)

3. DepthFlix로 돌아오면 정말 해제됐는지 확인해서 알려 줍니다. "이제 뽑아도 됩니다"가 나온 뒤에 뽑으세요.

안드로이드는 앱이 USB를 직접 해제하지 못하게 하므로, 해제할 수 있는 화면까지 바로 데려다 줍니다.

### 설치

1. [Releases](../../releases)에서 `DepthFlix-S25Ultra-*.apk`를 받아 설치합니다.
2. 처음 실행할 때 **저장소** 권한을, 3D를 처음 볼 때 **카메라** 권한(눈 추적용)을 허용합니다.

패키지가 `com.nauty.p3d.glass`라 다른 DepthFlix와 함께 설치할 수 있습니다. 이전 버전 위에 덮어 설치하면 맞춰 둔 값이 그대로 남습니다.

### 잘 보는 법

- **거리 30~40 cm**에서 보세요. 20 cm처럼 너무 가까우면 2D가 됩니다.
- **앞카메라가 왼쪽**에 오게 가로로 듭니다.
- 겹치거나 뒤집혀 보이면 재생바의 **3D 조절**(위상)을 천천히 움직여 가장 선명한 곳에 둡니다. 폰이나 고개를 기울일 때 깨지면 재생바의 **자동 ›**에서 **자동 기울기**가 켜져 있는지 봅니다.
- 2D 영상의 입체감이 너무 세거나 약하면 ⚙ 설정 › **깊이**를 조절합니다.
- 처음 쓰는 폰·필름이면 목록 위 **3D 맞추기** › **가로·세로 줄 맞추기**부터 하세요.

### 빌드

`glassGithub` 플레이버입니다(`app3d/app/src/glass/`).

```
cd app3d
gradlew assembleGlassGithubRelease
```

- github 배포판은 Leia 백엔드도 함께 컴파일하므로 `app3d/app/libs/redmagic/leia-cnsdk*.jar`가 **컴파일에만** 필요합니다. APK에는 들어가지 않고 S25에서는 쓰이지 않습니다.
- 필름 렌즈 값(간격 1.51207, 기울기 −0.19057)은 S25 Ultra(SM-S938N)에서 측정한 값입니다.

Leia 태블릿용 원래 설명: [docs/README.leia.ko.md](docs/README.leia.ko.md)

---

## English

The **Galaxy S25 Ultra + SpatialGlass 3D film** edition of [DepthFlix](https://github.com/nautymac/DepthFlix) (originally for Leia tablets). Watch in 3D on the phone, without glasses:

- SBS and TB 3D videos and photos, as they are.
- Ordinary 2D videos and photos, given depth and shown in 3D.
- **Another app's screen** (YouTube, for example), turned 3D right where it is (Screen 3D).

The film is **only a lens**: the phone has no 3D engine, so the app does two things itself. All of it happens on the phone; no camera image or photo leaves it.

- **Weaving**: both eyes' pictures are mixed per pixel to match the film's lenses, with blending curves measured separately for red, green and blue.
- **Eye tracking**: the front camera finds both irises about 60 times a second. It reads how far your eyes are and how the line between them is tilted, and sets the weave for that (auto tilt).

### The 3D tile in Quick Settings

Put the **3D** tile in the Quick Settings panel (swipe down from the top of the screen) and you can turn the app you are watching, YouTube for example, into 3D without opening DepthFlix.

![The 3D tile in Quick Settings](docs/images/screen3d-tile.png)

- **Tap it** and Screen 3D starts. In the screen-sharing window leave **"Share one app"** and choose the app to watch in 3D. The full steps are in [How to use, 4](#how-to-use) below.
- **Tap it while it is on** and Screen 3D ends. The tile is shown lit while Screen 3D is running.
- **Adding the tile**: installing DepthFlix does not put the tile there by itself, because Android does not let an app add its own tile. Add it one of these two ways.
  - Tap **Add** in the window that appears the first time DepthFlix opens.
  - In the panel's **edit** screen (the pencil), find **DepthFlix › 3D** and drag it in.

![The DepthFlix 3D tile in the Quick Settings edit screen](docs/images/screen3d-tile-add.png)

### What's new in v1.5.8

- **The phase slider stays on screen**: in v1.5.6–v1.5.7 the phase slider opened with **3D tune** ran off the left edge of the screen and cut its label. It now stays on screen.

### What's new in v1.5.7

- **The phase slider no longer jumps at 0.99 → 1**: 3D tune's phase slider opens **centred** on the current value and goes half a turn each way. Pressing **+** at 0.99 carries on to 1.00, 1.01 instead of jumping back to the start (the phase goes round, so the picture carries on too).
- **−/+ on every Settings slider**: Convergence (1 px), Depth (0.01), and subtitle size, position and depth now have **−/+** on either side: one step a tap, more while held. Depth shows its value next to its name.
- **Convergence: Source as is (0)** replaces **Auto convergence**, which could not grab a frame from some videos (.webm and others) and only said it could not measure. Convergence is kept per video and photo.
- **Aspect fine-tune slider removed**: the **Aspect** button (auto → zoom to fill → 16:9 …) stays.

### What's new in v1.5.6

- **The 3D buttons moved to the play bar**: **Auto › · 3D tune**, which floated at the picture's top right, are now on the **play bar at the bottom** (tap the picture to show it). Nothing sits over the picture any more.
  - **3D tune** opens the **phase** alone, and the new **Brightness** button opens **brightness and contrast**, each right **above its button**.
  - The **Track** row is gone (since v1.5.4 the weave does not follow your head's position, so it changed nothing). Its saved value is kept.
  - The play bar's and the Settings panel's buttons now share one size and look, with less empty space between the Settings buttons.
- **AI depth removed**: AI depth (2D→3D) and Screen 3D's **AI 3D** are gone. The download went from about 195 MB to about 44 MB. 2D videos and photos get their 3D from the tilt as before (strength: ⚙ Settings › **Depth**).
- **Last viewed in each folder**: open a folder and the photo you last viewed there is marked **◀ last viewed**, the last video **◀ last watched**, with the list scrolled near it. USB folders too.
- **Screen 3D**:
  - **Source** now toggles between **16:9** (an ordinary video with bars at the sides, 2560×1440) and **Full SBS** (a 32:9 video with bars above and below, 3120×877). The old **Full** (3120×1440) took the bars as picture, so full SBS came out flat.
  - **Phase** is kept for Screen 3D alone; changing it there no longer moves the player's. The phase slider starts **centred** on the current value and goes half a turn each way (no more running into its end near 0 or 1).
  - New **Swap eyes** button (for videos with the eyes the other way round).
  - The menu is narrower and opens left of the back / home buttons at the right edge; the brightness, contrast and phase sliders use its whole width.
- **Only a tap opens the play bar**: a photo swipe that fell short used to count as a tap and kept opening the bar.
- **Phase per video and photo**: moving the phase back to the value the file opened with is kept too (it used to be skipped).

### What's new in v1.5.5

- **No more photo name pop-up**: moving to another photo with ◀◀ ▶▶ showed "n / N  file name" over the menu every time, covering the picture. Nothing pops up now: the photo number is on the play bar, and the file name sits on the play bar **right of Settings** (one line, shortened if long).

### What's new in v1.5.4

- **Auto tilt (new)**: 3D used to break when the phone turned 2–3° like a steering wheel, or the head tilted. The front camera now reads the tilt of the line between your eyes and moves the phase by itself. **It is on from the start.**
  - While playing, tap **Auto ›** left of **3D tune** at the top right to show the **Auto tilt on/off** button; tap it again to hide it. Shown or hidden is remembered.
- **Fixed weave**: the weave no longer moves with your head's position (sideways or up and down). 3D held steadier this way. So the **Track** row is gone from the 3D tune bar. The camera is still used for the distance correction and auto tilt.
- **Phase per video and photo**: change the phase while watching and it is kept for that file; the file opens with it next time. A file **moved** to another folder keeps it too, as long as its name and size are the same.
- **AI depth starts off.** Turn it on with the **AI depth off** button on the play bar.

### What's new in v1.5.3

- **Opening a USB drive the first time**: the first USB tap opened Android's permission screen (a folder picker) with no explanation, so it looked like some other file app. DepthFlix now tells you what to tap first ("Use this folder", then "Allow"). After that one time, USB opens the drive inside DepthFlix straight away.
- While you browse the drive, the path line also ends with "tap USB again to unmount".

### What's new in v1.5.2

- **Continue watching**: the last video or photo is one row at the top of the list. Tap it to go on from where you were; when you come back you land in that file's folder. The video lists also show how far you got (`▸ 42:10 / 1:58:00`, or `✓` when finished).
- **Releasing a USB drive**: while browsing the drive, tap **USB** once more and My Files opens on that drive, where you can unmount it. See [5. Removing a USB drive](#how-to-use) below.
- **Videos with the same name**: same-named videos in different folders no longer share one position, and closing a video right after opening it no longer loses its position.
- Wider value labels on the 3D tune bar ("Contrast 1.15" wrapped onto two lines in English).

### What's new in v1.5.1

- **The 3D tune bar always closes by itself.** It used to close only after a phase change, so it stayed up if you changed just the brightness or contrast. Now it closes 1.5 s after you lift your finger whatever you changed, and after 5 s if you only opened it.
- **The order on the 3D tune bar** is now, from the top: brightness · contrast · track · phase, the same as in the Screen 3D menu.
- Wider value labels in the Screen 3D menu ("Contrast 0.99" wrapped onto two lines in English).

### What's new in v1.5.0

- **Screen 3D (new)**: watch a **side-by-side video playing in another app**, such as YouTube, **in 3D where it is**. No downloading, no sending it to DepthFlix. An ordinary 2D screen can be watched in **AI 3D** too. See [4. Another app's screen in 3D](#how-to-use) below.
  - Start it from the **3D tile** in Quick Settings or the **Screen 3D** button on the list screen.
  - While in 3D, swipe from right to left for the menu: mode (SBS 3D / AI 3D) · source · aspect · brightness · contrast · phase · 3D off.
  - Measured on the S25 Ultra: capture and drawing both at 120 frames a second.
- **The 3D setup button shows in landscape only.** Lining up the lens is done once, and the tool is used in landscape anyway, so the button is left out of the row in portrait. Turn the phone to landscape and it appears.

### What's new in v1.4.3

- **Swipe through photos**: while viewing a photo, swipe left for the next one and right for the previous one. A swipe does not pop up the file name, so you see only the pictures. The ◀◀ ▶▶ buttons still show the name.

### What's new in v1.4.2

- **3D corrected for viewing distance**: the left and right edges of the screen no longer drift out of 3D when you watch from closer or farther away. The whole screen lines up, not only the middle.
  - Measured on an S25 Ultra facing a mirror, its front camera reading the screen from 28–43 cm. At 43 cm the phase difference across the screen went from 0.22 to 0.01 of a lens period.
  - If the edges look worse after the update, run **3D setup › Line up the lens** once more.
- **Reset to defaults** asks first, and the next window offers **Undo**.

### What's new in v1.4.0

- **2D→3D by AI depth**: 2D videos and photos get their depth from AI. People and objects now sit at their real distances, instead of the whole picture tilting as before.
  - Edges are smoothed so no thin lines appear around objects.
  - On a scene cut the depth starts over at once.
- **Photos**:
  - Portrait photos and screenshots are no longer mistaken for top-bottom (TB) 3D.
  - Camera photos taken upright (HEIC too) show upright, not on their side.
- **Aspect "zoom to fill"**: fills the screen keeping the video's own shape; only what spills over (top and bottom) is cut. Remembered per file.
- **Play bar**: sits at the very bottom of the screen.
- **Brightness and contrast in 3D setup**: the same **3D tune** bar as the player, top right in 3D setup.
- **YouTube sharing**: a shared YouTube link (live streams too) plays as video even while the list shows photos.
- **3D tune bar**: closes by itself 1.5 s after you change the phase and lift your finger.

### Features

**Watching in 3D**

| Feature | What it does |
|---|---|
| **Screen 3D** | Watch an SBS video on **another app's screen** (YouTube and so on) in 3D. Start it from the **3D** tile in Quick Settings or the **Screen 3D** button on the list. The tile can be pulled down and tapped **from any screen**, so 3D starts without leaving the app you are watching. Works only with the phone's screen resolution at 3120×1440 (WQHD+) and the app filling the screen. |
| **Auto detection** | Tells SBS, TB (half and full) and 2D apart from the pixels; very wide videos (32:9 and the like) are SBS by their size alone. If it is wrong, pick the layout in Settings; **↺ Back to automatic detection** undoes that. |
| **2D → 3D** | 2D videos and photos get their depth from a front-to-back tilt of the picture. Set the strength with the **Depth** slider in Settings. |
| **3D ↔ 2D** | ⚙ Settings › **Output**. In 2D the camera (eye tracking) is off too. A tap on the picture shows or hides the play bar. |
| **Photos** | Switch the list to **Photos** to browse photo folders in 3D; ◀◀ ▶▶ at the bottom go to the previous/next photo. You can also **swipe left or right** on the picture (left = next). Nothing pops up over the picture: the photo number and file name are on the play bar (right of Settings). |

**Picture**

| Feature | What it does |
|---|---|
| **Aspect** | Settings › **Aspect** steps through: auto → **zoom to fill** → 16:9 → 2.40:1 → 1.85:1 → 4:3 → fill (stretch). Remembered per file. |
| **Brightness and contrast lift** | Film 3D is dimmer because each eye gets only part of the pixels. Lifted by default (brightness 1.4, contrast 1.15); change it on the 3D tune bar. |
| **Dead-centre placement** | The picture sits in the exact centre of the panel with equal bars, whatever the camera cutout does to the window. |

**3D tune bar** (while playing, **3D tune · Brightness** on the play bar; tap the picture to show it)

| Button | Opens | When |
|---|---|---|
| **3D tune** | Phase | The picture looks doubled or inside-out. Slide slowly to the sharpest point. |
| **Brightness** | Brightness · Contrast | 3D looks dim or flat. |

The bar opens right above the button you tapped. Saved, and shared with the 3D setup tool. The phase is also kept per video and photo. **Auto ›** on the play bar shows or hides **Auto tilt on/off**. The bar closes by itself 1.5 s after you change something and lift your finger, and after 5 s if you only open it.

**Settings panel** (while playing, **⚙ Settings** at the bottom)

| Item | What it does |
|---|---|
| **Source** | Pick 2D / SBS / TB (half, full) by hand; remembered for that file. |
| **Output** | 3D or 2D output. |
| **Swap L/R** | Swaps the two eyes' pictures (for SBS that looks inside-out). |
| **Depth** | Strength of the 2D→3D depth (its value shows next to the name). |
| **Convergence** | Moves the whole picture in front of or behind the screen. **−/+** move it 1 px at a time; **Source as is (0)** resets it. Kept per video and photo. |
| **Subtitles** | Choose, size, position (raise from the bottom), depth (how far they float out). |
| **Audio track** | Choose among sound tracks. |
| **Delete file** | Deletes the file being shown (cannot be undone). |

![The Settings panel: −/+ on the Depth, Convergence and subtitle sliders (v1.5.7)](docs/images/player-settings-en.png)

**Where to open things from**

| Feature | What it does |
|---|---|
| **Videos and photos on the phone** | Pick from the folder list; long-press a folder to pin it to the top. Videos resume where you left off. |
| **Continue watching** | The last video (or photo, in Photos) is shown at the top of the list. YouTube and network playback are not listed. Long-press to remove it or turn it off. |
| **Last viewed in each folder** | Open a folder and the photo or video you last viewed there is marked **◀ last viewed / last watched**, with the list scrolled near it. |
| **USB drives** | The **USB** button above the list. Allow the drive once, then browse its folders, videos and photos. Long-press to pick another drive. Tap it once more while browsing the drive to open the unmount screen. |
| **YouTube** | In the YouTube app, **Share → DepthFlix**, or paste the link in **Open URL / stream**. Live streams work. Pick the quality and subtitle language; the quality you pick becomes the default. |
| **URL · SMB · DLNA** | **Open URL / stream** opens a stream address, a Windows shared folder (SMB) or a media server (DLNA: Plex, Jellyfin and others). |
| **From other apps** | "Open with → DepthFlix" a video or photo from the gallery or a file manager. |

**Subtitles and sound**

- Subtitle files next to the video (.srt, .smi and others) are picked up automatically (USB included, Korean first); otherwise the video's built-in subtitles are turned on.
- DTS and AC3 sound play too (FFmpeg).

**3D setup tool** (**3D setup** above the list)

- Lines up the film's lenses (horizontal and vertical) with one big button.
- Shows SBS photos in 3D; six SBS game screenshots come built in.
- **3D tune** (phase) and **Brightness** (brightness, contrast) at the top right.

### How to use

**1. Once: line up the lens (horizontal and vertical lines)**

Hold the phone **in landscape** and **3D setup** appears at the top of the list screen (it is hidden in portrait). Tap it: it opens in 2D with a short guide; built-in pictures give you 3D to look at right away (long-press, then ◀ ▶).

![The 3D setup button on the list screen](docs/images/list-buttons-en.png)

![First screen of 3D setup: guide and line-up button](docs/images/tool-guide-en.png)

- Hold the phone in landscape with the **front camera on the left**, always.
- The **green dot at the top left** (camera in use) must be on: that is the eye tracking working.
- From 30–40 cm, tap the big green button **Line up the lens**.

![Line-up screen: adjust with the slider or −/+, then Save](docs/images/tool-lineup-step1-en.png)

Adjust with the slider or −/+ until the red stripes you see through the film run **parallel to the middle line**, then tap **Save**. Step 1 (horizontal) then step 2 (vertical); after step 2 it goes straight to 3D.

![Step 1, horizontal: thick bars parallel to the middle line](docs/images/lineup-1-horizontal.png)

![Step 2, vertical: thin lines parallel to the middle line](docs/images/lineup-2-vertical.png)

In 3D setup, **press and hold one finger (about 1 s)** for the menu at the bottom: add photos · ◀ prev / next ▶ · line up the lens · reset to defaults · close.

![The menu from a one-finger long press](docs/images/tool-menu-en.png)

**2. Watching**

- Pick a video or photo from the list and it opens in 3D. **Photos / Videos** at the top switches the list.
- **Continue watching**: tap the `▶ Continue` row at the top of the list to go on from where you were. A photo opens at its place in its folder. When you come back you land in that file's folder.

  ![The Continue row at the top of the list (Photos)](docs/images/continue-row.png)

  *The screenshot is in Korean. "▶ 이어보기" is ▶ Continue: the last photo's file name, its place in the folder (162 of 1925), and "USB" because it is on a USB drive. Buttons above: Videos · Open URL / stream · USB · 3D setup · Screen 3D.*

  - If the last item is on a USB drive that is unplugged, the row says so, and the last item on the phone is shown too.
  - Long-press the row to remove it or turn it off; turn it on again in ⚙ Settings while playing.
- Tap the picture for the play bar: list · ◀◀ ❚❚ ▶▶ · position · Auto › · Brightness · 3D tune · ⚙ Settings. Tap again to hide it.
- Open a folder and the photo or video you last viewed there carries a **◀** mark.
- To fill the screen with a 16:9 video, set ⚙ Settings › **Aspect** to "zoom to fill".

**3. Fine-tuning while watching: 3D tune**

On the play bar, tap **3D tune** for the phase slider, or **Brightness** for brightness and contrast, which open right above it (see the "3D tune bar" table above). If things get messed up: **Reset to defaults** in the 3D setup menu. It asks first, and the next window offers **Undo**.

![The phase slider, opened with 3D tune on the play bar (v1.5.8)](docs/images/player-3d-tune-en.png)

**4. Another app's screen in 3D: Screen 3D**

Play a side-by-side video in another app such as YouTube, and watch that screen in 3D as it is.

1. **Start**: tap the **3D** tile in the Quick Settings panel, or the **Screen 3D** button on the DepthFlix list screen.

   ![The 3D tile in Quick Settings](docs/images/screen3d-tile.png)

   ![The Screen 3D button on the list screen (portrait)](docs/images/screen3d-list-button-en.png)

   - **The tile works from anywhere.** On the home screen, in YouTube, a browser or a game: swipe down from the top of whatever you are looking at and tap **3D**. There is no need to open DepthFlix first, and you do not leave the app you are watching.
   - The first time DepthFlix opens it asks once whether to add the tile. Android does not let an app add its own tile, so you have to tap **Add** yourself. To add it later, drag "3D" in from the panel's edit screen.
2. **Pick the app**: when the screen-sharing window appears, leave it on **"Share one app"**, tap **Next**, and choose the app to watch in 3D.
   - "Share entire screen" does not work: the 3D picture the app draws would be captured again and fill the screen with thin lines. If you choose it, the app notices and asks again.
3. **Turn 3D on**: in that app, play the SBS video full screen, hold the phone in landscape (front camera on the left) and tap the round **3D** button on the screen.

   ![The floating 3D button](docs/images/screen3d-bubble.png)

   - The button can be dragged anywhere. A long press ends Screen 3D (so does tapping the tile again).
4. **Adjust**: while in 3D, **swipe from right to left** and a menu comes in on the right. It hides itself shortly after you change something.

   ![The menu, opened while watching in 3D (v1.5.5: the Mode button is gone, Swap eyes is new)](docs/images/screen3d-menu-en.png)

   | Menu | What it does |
   |---|---|
   | **Source** | Which part of the screen is the SBS picture. Each tap switches between **16:9** (an ordinary video with bars at the sides, 2560×1440) and **Full SBS** (a 32:9 video with bars above and below, 3120×877). |
   | **Aspect** | As in the player: auto → zoom to fill → 16:9 → 2.40:1 → 1.85:1 → 4:3. |
   | **Brightness · Contrast** | Sliders, the same values as the player's. |
   | **Phase** | Kept for Screen 3D alone. The slider starts centred on the current value and goes half a turn each way. |
   | **Swap eyes** | Swaps the two eyes' pictures (for videos with the eyes the other way round). |
   | **3D off** | Turns 3D off and shows the app again. |

Good to know:

- The phone's **screen resolution must be 3120×1440 (WQHD+)** (Settings › Display › Screen resolution). The film's pattern is drawn pixel by pixel, so it does not turn on at other resolutions.
- The app you watch must fill the **whole screen**. It does not turn on in split screen or a pop-up window.
- While in 3D, touches do not reach the app underneath. To use the app, tap **3D off** in the menu, then turn it back on with the 3D button.
- Videos in apps that block screen capture (Netflix and the like) cannot be watched this way.
- YouTube shows a 16:9 video with bars at the sides: use **Source: 16:9**. A very wide full-SBS (32:9) video gets bars above and below: use **Source: Full SBS**.

**5. Removing a USB drive**

1. While you browse the drive, the **USB** button shows a small "Again: unmount" on its second line. Tap it once more.
2. My Files opens on that drive. Tap **⋮** at the top right, then **Unmount**. Do not tap **Format**, right below it: it erases the whole drive.

   ![My Files on the USB drive: Unmount in the ⋮ menu](docs/images/usb-unmount.png)

   *The screenshot is in Korean. Menu from the top: Select · View · Add folder · **Unmount (마운트 해제)** · Format (포맷) · Trash · Settings. "USB 저장장치 1" is USB storage 1.*

3. Back in DepthFlix, it checks that the drive is really unmounted and tells you. Unplug it after "You can unplug it now".

Android does not let an app unmount a drive itself, so DepthFlix takes you straight to the screen that can.

### Install

1. Download `DepthFlix-S25Ultra-*.apk` from [Releases](../../releases) and install it.
2. Allow **storage** on first launch and the **camera** (eye tracking) the first time you watch in 3D.

Its package is `com.nauty.p3d.glass`, so it installs next to other DepthFlix builds. Installed over an earlier version, your settings are kept.

### Getting a good picture

- Watch from **30–40 cm**. Much closer (about 20 cm) it turns 2D.
- Hold the phone in landscape with the **front camera on the left**.
- If the picture looks doubled or inside-out, slide the phase (**3D tune** on the play bar) slowly to the sharpest point. If it breaks when you tilt the phone or your head, check that **Auto tilt** is on under **Auto ›** on the play bar.
- If the depth of a 2D video is too strong or too weak, change ⚙ Settings › **Depth**.
- On a new phone or film, start with **3D setup** › **Line up the lens**.

### Build

It is the `glassGithub` flavour (`app3d/app/src/glass/`).

```
cd app3d
gradlew assembleGlassGithubRelease
```

- The github distribution also compiles the Leia backend, so `app3d/app/libs/redmagic/leia-cnsdk*.jar` is needed **at compile time only**; it is not packaged and never used on the S25.
- The film's lens values (pitch 1.51207, slant −0.19057) were measured on an S25 Ultra (SM-S938N).

Original Leia tablet documentation: [docs/README.leia.en.md](docs/README.leia.en.md)

---

### Third-party / 사용한 외부 구성 요소

- **MediaPipe** face landmarker (eye tracking) — Apache-2.0.
- **FFmpeg** (DTS/AC3 audio), **ExoPlayer/Media3**, **yt-dlp** (via youtubedl-android) — see their licenses.

---

Not affiliated with Samsung, the film's maker or Leia.
