# 🥊 Stick Fighter

> A full-featured 2D fighting game inspired by **Street Fighter**, built entirely in **Java (Swing)** — from scratch, with no game engine.

![Java](https://img.shields.io/badge/Java-Swing-orange?logo=java&logoColor=white)
![Status](https://img.shields.io/badge/Status-Playable_Prototype-yellow)
![Year](https://img.shields.io/badge/Year-2021-blue)

---

## 📖 About

**Stick Fighter** is a local-multiplayer fighting game developed as a solo project for the *Object-Oriented Programming (APO)* course at **IMT Mines Alès** (2021). While nominally a group project (team of 3), the entire codebase was written by a single developer as a personal challenge — long before the era of generative AI.

The goal was simple: **recreate Street Fighter in Java**. The result is a playable 2D fighter with animated sprite characters, projectile attacks, combo systems, multiple stages, and gamepad support. The architecture is fully modular and designed to be extensible — adding a new character is as simple as dropping a folder with GIF sprites and an XML config file.

---

## 🎮 Features

### Combat System
- **Hitbox-based collision detection** — precise hit detection for all attacks
- **Combo system** — input sequence detection for special moves (hadoken, etc.)
- **Light & heavy attacks** — punches, kicks, with different damage values
- **Projectiles** — ranged attacks with animated sprites and collision
- **Guard / Block** — defensive mechanic to reduce incoming damage
- **Crouch attacks** — crouch and crouch-walk mechanics
- **Air attacks** — jump attacks with dedicated sprites
- **Knockback** — characters react to being hit with knockback physics
- **Gravity system** — realistic jump arcs and ground detection
- **Health bars** — animated HP bars for both players

### Characters (4 Playable Fighters)
Each character has a full set of **GIF-animated sprites** for every action:

| Character | Based On | Animations |
|-----------|----------|------------|
| **Ken** | Street Fighter | Idle, walk, crouch, jump, punch, kicks (light/heavy), hadoken, death, projectile |
| **Ryu** | Street Fighter | Idle, walk, crouch, jump, punch, kicks (light/heavy), hadoken, death, projectile |
| **Louffi** | One Piece (Luffy) | Idle, walk, crouch, guard, jump, punch/kick (light/heavy), air attacks, death, projectile |
| **Stickman** | Original | Idle, walk, crouch, jump, punch, kicks, death, projectile |

Each character's stats (HP, attack, defense, speed) are defined in **XML configuration files**, making the game easily extensible.

### Stages
- **5 stage backgrounds** (JPG/PNG) — selectable arenas for fights
- Wall collision detection on both sides of the stage

### Controls & Input
- **Keyboard** — full keyboard support for 2-player local multiplayer
- **Gamepad / Controller** — gamepad support via a Python bridge (`manette.py`)
- Customizable key bindings per player

### UI & Menus
- **Main menu** — with animated GIF background and music
- **Character selection screen** — visual character picker with preview images
- **Pause menu** — with frosted glass blur effect (real-time background blur)
- **End-of-game screen** — victory/defeat display with replay option
- **Move list** — in-game reference table for all moves and combos

---

## 🏗️ Architecture

The project follows an **object-oriented modular architecture** — each game system is its own class:

```
src/stickfighter/
├── Animation.java           # Sprite animation engine (GIF playback)
├── BarreDeVie.java          # Health bar rendering & logic
├── Combos.java              # Combo input detection system
├── FrameChoixPersonnage.java # Character selection screen
├── FrameJeu.java            # Game frame (stage, pause menu, end screen, blur FX)
├── Hitbox.java              # Hitbox collision detection
├── InterfaceJeu.java        # Main game loop & rendering coordinator
├── Joueur.java              # Player entity (wraps a Personnage)
├── Manette.java             # Gamepad input handler
├── Menu.java                # Main menu (animated background, music)
├── Personnage.java          # Character class (movement, attacks, physics, AI)
├── Projectile.java          # Projectile entity (movement, collision, sprites)
└── ressources/
    ├── fond/                # Stage backgrounds (5 arenas)
    ├── ken/                 # Ken: animations, menu image, projectiles, stats XML
    ├── ryu/                 # Ryu: animations, menu image, projectiles, stats XML
    ├── louffi/              # Louffi: animations, menu image, projectiles, stats XML
    ├── stickman/            # Stickman: animations, menu image, projectiles, stats XML
    ├── menu/                # Main menu assets (background, animated GIF)
    ├── son/                 # Sound effects (menu music)
    └── manette.py           # Python gamepad bridge script
```

### Key Design Decisions
- **XML-driven character stats** — HP, attack power, defense, and speed are loaded from `stat.xml` files, making it trivial to add or rebalance characters
- **GIF-based animations** — each action state has its own animated GIF sprite, managed by the `Animation` class
- **Modular class design** — clean separation between rendering (`FrameJeu`), game logic (`Personnage`, `Hitbox`, `Combos`), and input (`Manette`, key bindings)
- **No external game engine** — everything is built on top of Java Swing (`JLayeredPane`, `JPanel`, `Graphics2D`)

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK 8+** (tested with Java 18 and 21)

### Build & Run

The gamepad module (`Manette.java`) depends on Jython which is not bundled. To build without it, stub the file first:

```bash
# 1. Prepare a build directory with sources + resources
mkdir -p /tmp/stickfighter_build
cp -r src/stickfighter /tmp/stickfighter_build/

# 2. Stub out Manette.java (Jython dependency not included)
cat > /tmp/stickfighter_build/stickfighter/Manette.java << 'EOF'
package stickfighter;
public class Manette { }
EOF

# 3. Compile
javac -d /tmp/stickfighter_build /tmp/stickfighter_build/stickfighter/*.java

# 4. Run (from the project root so sound files resolve correctly)
cd "$(git rev-parse --show-toplevel 2>/dev/null || pwd)"
java -cp /tmp/stickfighter_build stickfighter.InterfaceJeu
```

> **Tip:** On the intro screen, press **any key** to open the main menu, or press **Enter/Escape** to fast-launch a Ken vs Ken match.

### Alternative: NetBeans
Open the project in **NetBeans** and hit **Run (F6)** — the project includes all NetBeans config files.

### Gamepad (optional)
Gamepad support requires [Jython](https://www.jython.org/). With Jython installed, the `Manette.java` class runs the Python bridge script `ressources/manette.py` to read controller inputs.

---

## 🛠️ Tech Stack

| Technology | Usage |
|------------|-------|
| **Java (Swing)** | Core game engine, rendering, UI |
| **XML** | Character stat configuration |
| **GIF sprites** | Character animations |
| **Python** | Gamepad input bridge |
| **NetBeans** | IDE / Build system (Ant) |

---

## 📌 Project Status

This is a **playable prototype** — the core game loop works and you can fight, but there's a lot of room for improvement:

- **Animations** — sprite GIFs are functional but could be smoother / higher resolution
- **Balancing** — character stats and combo damage aren't fully balanced
- **Sound** — only menu music is implemented; no in-game SFX
- **Gamepad** — requires Jython which adds friction; could be replaced with a pure Java input library
- **Polish** — no round system, no score tracking, no AI opponent

The architecture is **modular by design**: adding a new character only requires a new folder with GIF sprites, a projectile sprite, a menu image, and a `stat.xml` config file. The game engine picks it up automatically.

---

## 👥 Credits

- **Developer**: Sami Cakiral — sole developer of the entire codebase
- **Course**: APO (Programmation Orientée Objet) — IMT Mines Alès, 2021
- **Team**: Cakiral, Birlan, Aissa Abdi (group project, single developer)

---

## 📜 License

Academic project — IMT Mines Alès, 2021.
