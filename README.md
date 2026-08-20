# ❌⭕ Tic-Tac-Toe (Java Edition)

> **Σημείωση / Disclaimer:** Η συγκεκριμένη εργασία αναπτύχθηκε με τη μέθοδο του **Vibe Coding** (AI-assisted development / Prompt-driven coding), αξιοποιώντας σύγχρονα εργαλεία Τεχνητής Νοημοσύνης για την αρχιτεκτονική, την υλοποίηση των design patterns και τη σχεδίαση του γραφικού περιβάλλοντος (GUI).

---

## 📌 Περιγραφή Έργου

Το παρόν project αποτελεί μια προηγμένη υλοποίηση του κλασικού παιχνιδιού **Τρίλιζα (Tic-Tac-Toe)** σε γλώσσα **Java**. Η εφαρμογή συνδυάζει καθαρή αντικειμενοστρεφή αρχιτεκτονική (OOP) με σχεδιαστικά πρότυπα (Design Patterns), προσφέροντας τόσο κλασικό όσο και σύγχρονο γραφικό περιβάλλον (GUI), καθώς και διαφορετικά επίπεδα τεχνητής νοημοσύνης (AI) για τον υπολογιστή.

---

## ✨ Χαρακτηριστικά (Features)

- 🎮 **Διπλό Γραφικό Περιβάλλον (GUI):**
  - **GameGUI:** Κλασική, απλή και καθαρή διεπαφή.
  - **ModernGameGUI:** Σύγχρονος σχεδιασμός με βελτιωμένη αισθητική και αλληλεπίδραση.
- 🤖 **Διαφορετικές Στρατηγικές AI (AI Strategies):**
  - **Minimax Algorithm (`MinimaxStrategy`):** Ανίκητος αλγόριθμος AI (απόλυτη στρατηγική).
  - **Heuristic / Rule-Based (`HeuristicStrategy`, `RuleBasedStrategy`):** Στρατηγικές βασισμένες σε κανόνες και ευρετικούς αλγορίθμους για διαφορετικά επίπεδα δυσκολίας.
- 🏗️ **Αρχιτεκτονική & Design Patterns:**
  - **Strategy Pattern:** Για την ευέλικτη εναλλαγή αλγορίθμων AI κατά τη διάρκεια του παιχνιδιού.
  - **Factory Pattern (`StrategyFactory`):** Για τη δυναμική δημιουργία των επιμέρους στρατηγικών AI.
  - **Clean OOP Structure:** Διαχωρισμός λογικής (`core`), σχεδιασμού (`strategy`), κατασκευής (`factory`) και περιβάλλοντος χρήστη (`gui`).

---

## 📁 Δομή Έργου (Project Structure)

```text
Tic-Tac-Toe--Java/
├── src/
│   ├── Main.java                   # Σημείο εκκίνησης της εφαρμογής (Entry Point)
│   ├── core/                       # Πυρήνας της λογικής του παιχνιδιού
│   │   ├── Board.java              # Αναπαράσταση και λογική του πίνακα
│   │   ├── Game.java               # Διαχείριση ροής και κανόνων παιχνιδιού
│   │   └── AIPlayer.java           # Υλοποίηση του παίκτη AI
│   ├── strategy/                   # Στρατηγικές Τεχνητής Νοημοσύνης (Strategy Pattern)
│   │   ├── Strategy.java           # Interface στρατηγικής
│   │   ├── MinimaxStrategy.java    # Αλγόριθμος Minimax
│   │   ├── HeuristicStrategy.java  # Ευρετική στρατηγική
│   │   └── RuleBasedStrategy.java  # Στρατηγική βασισμένη σε κανόνες
│   ├── factory/                    # Κατασκευαστικά πρότυπα
│   │   └── StrategyFactory.java    # Factory για τη δημιουργία των AI Strategies
│   └── gui/                        # Γραφικό Περιβάλλον Χρήστη (Swing/AWT)
│       ├── GameGUI.java            # Κλασικό GUI
│       └── ModernGameGUI.java      # Μοντέρνο GUI
├── .gitignore
├── TicTacToe.iml
└── README.md
