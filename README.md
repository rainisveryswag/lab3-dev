# R4IN

> *by [@rainisveryswag](https://github.com/rainisveryswag)*

A sleek, dark-themed Android app built by **Yousra** that collects user profile data through a two-screen form flow, passing data between activities using Android's explicit Intent system.

---

## what it is

**R4IN** is a native Android application demonstrating inter-activity communication via Intents. The user fills out a profile form on Screen 1, hits **LAUNCH →**, and their data gets transmitted to Screen 2 where it renders as a clean terminal-style profile card.

Same concept as a classic registration form — but make it yours.

---

## screens

### screen 1 — the form

The entry point. Collects five fields:

| field label | what it is | required |
|---|---|---|
| `ALIAS` | full name | yes |
| `SIGNAL` | email address | yes |
| `LINE` | phone number | no |
| `DROP` | street address | no |
| `ZONE` | city | no |

- `ALIAS` and `SIGNAL` are mandatory — hitting **LAUNCH →** without them shows a toast error and blocks navigation.
- All other fields are optional and display `—` if left empty.

### screen 2 — profile card

Receives the data via Intent extras and renders it in monospace format:

```
> ALIAS    Yousra
> SIGNAL   yousra@gmail.com
> LINE     +212600000000
> DROP     123 somewhere
> ZONE     Casablanca
```

A **← BACK** button calls `finish()` to pop the activity and return to the form.

---

## how it works — the intent flow

This is the core Android concept the app demonstrates:

```
MainActivity
    │
    │  user fills form → taps LAUNCH →
    │  validation passes
    │
    └──► Intent i = new Intent(this, Screen2Activity.class)
         i.putExtra("alias",  sAlias)
         i.putExtra("signal", sSignal)
         i.putExtra("line",   sLine)
         i.putExtra("drop",   sDrop)
         i.putExtra("zone",   sZone)
         startActivity(i)
              │
              ▼
         Screen2Activity
              │
              └──► getIntent().getStringExtra("alias")  → display
                   getIntent().getStringExtra("signal") → display
                   ...
```

**Explicit Intents** directly name the target `Activity` class. This is the standard Android pattern for navigating between screens within the same app and passing lightweight data along with the navigation call.

---

## project structure

```
LAB3-main/
├── app/
│   └── src/main/
│       ├── java/com/example/lab3/
│       │   ├── MainActivity.java        ← Screen 1 logic
│       │   └── Screen2Activity.java     ← Screen 2 logic
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_main.xml    ← form UI
│       │   │   └── activity_screen2.xml ← profile card UI
│       │   └── values/
│       │       ├── colors.xml           ← neon palette
│       │       ├── strings.xml          ← app name
│       │       └── themes.xml           ← dark theme
│       └── AndroidManifest.xml          ← activity declarations
└── README.md
```

---

## tech stack

| | |
|---|---|
| Language | Java 11 |
| Min SDK | API 31 (Android 12) |
| Target SDK | API 36 (Android 15) |
| UI | Material Design 3 |
| Build | Gradle (Kotlin DSL) |
| Architecture | Two-Activity, Intent-based navigation |

---

## design system

The visual identity is built around a dark hacker aesthetic with two neon accent colors:

```
dark_bg       #0A0A0F   ← near-black background
dark_surface  #1A1A2E   ← elevated surfaces
neon_purple   #9B5CF6   ← primary / required fields
neon_cyan     #00E5FF   ← secondary / optional fields
text_primary  #F0F0FF   ← main text
text_muted    #555577   ← hints, labels, watermark
```

- **Purple** signals importance (required fields, main CTA)
- **Cyan** signals optional/secondary actions
- **Monospace** font on the profile card for that terminal output feel

---

## validation logic

```java
if (sAlias.isEmpty() || sSignal.isEmpty()) {
    Toast.makeText(this, "ALIAS and SIGNAL are required.", Toast.LENGTH_SHORT).show();
    return; // blocks navigation
}
```

Simple, intentional. Only the two fields that matter are enforced. Everything else is optional — the `safe()` helper in `Screen2Activity` handles nulls and empty strings gracefully by substituting `—`.

```java
private String safe(String s) {
    return (s == null || s.trim().isEmpty()) ? "—" : s.trim();
}
```

---

## how to run

1. Clone or download the project
2. Open in **Android Studio**
3. Let Gradle sync
4. Run on an emulator or physical device (API 31+)

No external dependencies, no network calls, no backend — fully self-contained.

---

## author

**Yousra** · `@rainisveryswag`
