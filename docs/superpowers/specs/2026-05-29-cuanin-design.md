# Cuanin — Design Spec
_Date: 2026-05-29_

## Overview
**Cuanin** adalah aplikasi personal finance & investment tracker untuk Android, targeting Indonesian millennials dan Gen Z (18–35 tahun). Aesthetic: "Dark Luxury Finance" — premium, modern, tidak corporate.

- **Tagline:** Kendalikan Uangmu
- **Package:** com.diellabs.cuanin
- **Language:** Java
- **minSdk:** 26 (Android 8.0)
- **targetSdk:** 36

---

## Architecture

**Pattern:** MVVM (Model → Repository → ViewModel → Fragment/Activity)  
**Navigation:** Navigation Component (single MainActivity + multiple Fragments)  
**Database:** Room (SQLite)  
**Async:** ExecutorService + Handler (background thread requirement)  
**Networking:** Retrofit 2 + OkHttp (CoinGecko API)  

### Package Structure
```
com.diellabs.cuanin
├── data/
│   ├── db/
│   │   ├── AppDatabase.java
│   │   ├── dao/ (TransactionDao, BudgetDao, AssetDao, UserDao)
│   │   └── converter/ (DateConverter)
│   ├── entity/
│   │   ├── Transaction.java
│   │   ├── Budget.java
│   │   ├── Asset.java
│   │   └── UserProfile.java
│   ├── repository/
│   │   ├── TransactionRepository.java
│   │   ├── BudgetRepository.java
│   │   ├── AssetRepository.java
│   │   └── UserRepository.java
│   └── network/
│       ├── ApiClient.java          (Retrofit instance)
│       ├── CoinGeckoService.java   (Retrofit interface)
│       └── model/ (CoinModel.java)
├── ui/
│   ├── onboarding/
│   │   ├── SplashActivity.java
│   │   ├── OnboardingActivity.java
│   │   ├── OnboardingAdapter.java
│   │   ├── SetupNameFragment.java
│   │   ├── CreatePinFragment.java
│   │   ├── ConfirmPinFragment.java
│   │   └── LoginPinFragment.java
│   ├── main/
│   │   └── MainActivity.java       (Launcher Activity setelah onboarding)
│   ├── home/
│   │   ├── HomeFragment.java
│   │   └── HomeViewModel.java
│   ├── transaction/
│   │   ├── TransactionFragment.java
│   │   ├── TransactionViewModel.java
│   │   └── AddTransactionBottomSheet.java
│   ├── budget/
│   │   ├── BudgetFragment.java
│   │   ├── BudgetViewModel.java
│   │   └── AddBudgetDialog.java
│   ├── portfolio/
│   │   ├── PortfolioFragment.java
│   │   ├── PortfolioViewModel.java
│   │   └── AddAssetDialog.java
│   ├── report/
│   │   ├── ReportFragment.java
│   │   └── ReportViewModel.java
│   └── profile/
│       ├── ProfileFragment.java
│       └── ProfileViewModel.java
└── util/
    ├── CurrencyFormatter.java
    ├── DateUtil.java
    ├── PdfExporter.java
    ├── CsvExporter.java
    └── ThemeManager.java
```

---

## Design System

### Colors — Dark Theme (Primary)
| Token | Hex | Usage |
|-------|-----|-------|
| background_primary | #0A0A0F | Screen background |
| background_card | #12121A | Card surfaces |
| background_elevated | #1C1C28 | Bottom sheets, dialogs |
| accent_violet | #6C63FF | Brand color, CTAs, active state |
| accent_teal | #00D4AA | Income, positive values |
| accent_red | #FF5252 | Expense, negative, danger |
| accent_gold | #FFB547 | Investment, portfolio |
| text_primary | #F0F0F5 | Main text |
| text_secondary | #8888A0 | Labels, captions |
| text_muted | #44445A | Placeholder, disabled |
| border_subtle | rgba(255,255,255,0.06) | Card borders |

### Colors — Light Theme
| Token | Hex |
|-------|-----|
| background_primary | #F5F5FA |
| background_card | #FFFFFF |
| background_elevated | #EEEEFC |
| (all accents same as dark) | — |
| text_primary | #0A0A1A |
| text_secondary | #666688 |

### Typography
| Role | Font | Usage |
|------|------|-------|
| Display | Space Grotesk Bold | App name, large headings |
| Body | Plus Jakarta Sans | UI text, labels |
| Mono | JetBrains Mono | Currency amounts, stats |

### Visual Language
- Glassmorphism cards: semi-transparent background + backdrop-blur + border rgba(255,255,255,0.06)
- Rounded corners: 16–24dp pada cards, 12dp pada chips/buttons
- Glow shadows: `box-shadow` with color (no harsh grey drop shadows)
- Gradient accents: violet (#6C63FF) → teal (#00D4AA) sweep
- Grain texture overlay: 3–5% opacity di backgrounds
- Icons: stroke style, 1.5px weight (Material Symbols / Phosphor style)

---

## Screens & Features

### PHASE 1 — Onboarding & Auth
| # | Feature | Screen/Component |
|---|---------|-----------------|
| 1 | Splash Screen | SplashActivity — logo centered, gradient bg, auto-navigate |
| 2 | Onboarding Slides | OnboardingActivity — 3 slides ViewPager2, skip/next/mulai |
| 3 | Setup Nama User | SetupNameFragment — text input, simpan ke SharedPreferences |
| 4 | Buat PIN | CreatePinFragment — 6-dot PIN input custom view |
| 5 | Konfirmasi PIN | ConfirmPinFragment — re-enter PIN, validasi match |
| 6 | Login PIN | LoginPinFragment — masukkan PIN, shake animation jika salah |
| 7 | Biometrik | BiometricPrompt API — fingerprint/face sebagai alt login |

**Auth flow:** SplashActivity cek SharedPreferences → jika belum setup: Onboarding → Setup → PIN; jika sudah setup: LoginPin (+ biometrik). Setelah login → Intent ke MainActivity.

### PHASE 2 — Database
| # | Feature | Detail |
|---|---------|--------|
| 8 | AppDatabase | Room database singleton, versi 1 |
| 9 | Entity + DAO | Transaction, Budget, Asset, UserProfile + semua DAO dengan LiveData |
| 10 | Repository | Repository per entity, semua operasi di ExecutorService |

**Entities:**
```
Transaction: id, type(INCOME/EXPENSE), amount, category, note, date, wallet
Budget: id, category, limitAmount, month, year
Asset: id, name, symbol, type(CRYPTO/STOCK/GOLD), units, buyPrice, currentPrice, lastUpdated
UserProfile: id, name, avatarInitials, pinHash, biometricEnabled, theme
```

### PHASE 3 — Core UI
| # | Feature | Detail |
|---|---------|--------|
| 11 | MainActivity + Bottom Nav | 5 tabs: Home, Transaksi, Portofolio, Anggaran, Profil |
| 12 | Dashboard / Home | Hero saldo card (glassmorphism), quick actions 4 icon, transaksi terbaru RecyclerView |
| 13 | Add Transaction Sheet | BottomSheetDialogFragment, amount input, category chips, note, date, wallet, income/expense toggle |

**Home hero card:** Total saldo (JetBrains Mono, 36sp), pemasukan teal + pengeluaran red, mini sparkline 7 hari (MPAndroidChart LineChart simplified).

### PHASE 4 — Transaksi
| # | Feature | Detail |
|---|---------|--------|
| 14 | Transaction History | RecyclerView grouped by date, header "Hari ini / Kemarin / tgl" |
| 15 | Search & Filter | SearchView + filter chips: Semua, Pemasukan, Pengeluaran, Minggu, Bulan |
| 16 | Swipe Delete/Edit | ItemTouchHelper swipe left = delete (dengan confirm dialog), swipe right = edit |

### PHASE 5 — Anggaran
| # | Feature | Detail |
|---|---------|--------|
| 17 | Budget Screen | Sisa anggaran circular progress ring, daftar category budget cards |
| 18 | Add/Edit Budget Dialog | AlertDialog custom view: pilih category, set nominal, pilih bulan |
| 19 | Over-budget Warning | Banner merah muncul jika ada kategori melebihi budget, pulsing animation |

### PHASE 6 — Portofolio (+ Networking)
| # | Feature | Detail |
|---|---------|--------|
| 20 | Portfolio Screen | Total nilai + P&L overall, donut chart allocation, holdings RecyclerView |
| 21 | Donut Chart | MPAndroidChart PieChart — Saham (violet) / Kripto (gold) / Emas (teal) |
| 22 | Holdings + Sparkline | Per aset: nama, units, harga, P&L, mini sparkline 7 hari |
| 23 | Add/Edit Asset Dialog | Pilih tipe, nama, simbol, units, harga beli |
| — | **Retrofit + CoinGecko API** | Fetch live crypto prices (BTC, ETH, BNB, dll) dari `api.coingecko.com/api/v3/coins/markets?vs_currency=idr` |
| — | **Offline fallback** | Harga terakhir disimpan di Room (field `currentPrice`, `lastUpdated` di Asset) |
| — | **Tombol refresh** | Snackbar + retry button saat tidak ada koneksi |

**API:** `GET /coins/markets?vs_currency=idr&ids={comma_separated_ids}`  
Response fields yang dipakai: `id`, `current_price`, `price_change_percentage_24h`

### PHASE 7 — Laporan
| # | Feature | Detail |
|---|---------|--------|
| 24 | Reports Screen | Period tabs: Minggu / Bulan / Tahun |
| 25 | Area Chart | MPAndroidChart LineChart filled — pemasukan (violet) vs pengeluaran (red) |
| 26 | Category Bar Chart | MPAndroidChart BarChart — top 5 kategori pengeluaran |
| 27 | Export PDF | iTextAndroid — generate PDF tabel transaksi + summary, share via Intent |

### PHASE 8 — Profil & Settings
| # | Feature | Detail |
|---|---------|--------|
| 28 | Profile Screen | Avatar initials circle, nama, settings list grouped |
| 29 | Dark/Light Theme | AppCompatDelegate.setDefaultNightMode(), simpan ke SharedPreferences |
| 30 | Export CSV | Generate CSV string semua transaksi, share via Intent chooser |
| 31 | Backup & Restore | Export Room DB file ke Documents, import kembali |
| 32 | Hapus Semua Data | Confirm dialog 2 langkah, delete all Room tables + SharedPreferences |

### PHASE 9 — Polish & Release
| # | Feature | Detail |
|---|---------|--------|
| 33 | Skeleton Loading | Custom SkeletonView atau shimmer effect di semua screen dengan data |
| 34 | Stagger Animation | RecyclerView item slide-in dengan 50ms delay bertahap |
| 35 | Count-up Animation | ValueAnimator 0 → actual value (600ms) di saldo hero card |
| 36 | Empty States | Custom drawable per screen: belum ada transaksi, belum ada aset, dll |
| 37 | Pull-to-refresh | SwipeRefreshLayout di transaction list dan portfolio |
| 38 | Final Testing | Smoke test semua flow utama, fix crash/bug |
| 39 | README + Screenshots | Update README dengan screenshots dan cara install |
| 40 | Release APK v1.0.0 | `./gradlew assembleRelease`, sign APK |

---

## Requirements Checklist
- [x] **≥2 Activity:** SplashActivity (Launcher) + OnboardingActivity + MainActivity
- [x] **Intent:** SplashActivity → OnboardingActivity → MainActivity via explicit Intent
- [x] **RecyclerView:** Transaction list, Budget list, Holdings list, Recent transactions
- [x] **≥2 Fragment + Navigation Component:** Home, Transaction, Budget, Portfolio, Report, Profile (6 fragments)
- [x] **Background Thread (Executor/Handler):** Room ops via ExecutorService, UI update via Handler/LiveData
- [x] **Retrofit + API + refresh button:** CoinGecko API, Snackbar retry saat offline
- [x] **SQLite (Room) + SharedPreferences + offline:** Room untuk semua data, SP untuk user prefs & auth, offline fallback harga aset
- [x] **Dark/Light Theme:** AppCompatDelegate + SharedPreferences

---

## Git Strategy

**Remote:** https://github.com/fadhilmulyadi/cuanin  
**Timeline:** 29 Mei 2026 — 8 Juni 2026 (11 hari)  
**Commit rate:** 3–4 commit/hari, distribusi natural (tidak seragam)

### Branch Convention
```
main      ← production-ready, hanya merge dari release
develop   ← integration, semua fitur merge ke sini
feature/* ← satu branch per fitur, cabang dari develop
fix/*     ← bugfix, cabang dari develop atau main
chore/*   ← setup, config, docs
```

### Commit Format
```
type(scope): subject

Types: feat | fix | docs | chore | refactor | style | test
```

### Sample Commit Distribution (29 Mei – 8 Juni)
```
29 Mei  → chore: project init, git setup, min sdk, dependencies (3 commit)
30 Mei  → feat: splash screen, onboarding slides (3 commit)
31 Mei  → feat: setup name, create PIN, confirm PIN (4 commit)
1 Jun   → feat: login PIN, biometric auth (2 commit)
2 Jun   → feat: Room database, entities, DAOs (3 commit)
3 Jun   → feat: repositories, MainActivity, bottom nav (4 commit)
4 Jun   → feat: home screen, add transaction sheet (3 commit)
5 Jun   → feat: transaction history, search & filter, swipe actions (4 commit)
6 Jun   → feat: budget screen, dialogs, portfolio, charts (4 commit)
7 Jun   → feat: Retrofit CoinGecko, reports, profile, settings (4 commit)
8 Jun   → feat: polish, animations, empty states, release APK (3 commit)
```

---

## Dependencies (libs.versions.toml additions)
```toml
[versions]
room = "2.6.1"
lifecycle = "2.8.7"
navigation = "2.8.9"
retrofit = "2.11.0"
okhttp = "4.12.0"
mpandroidchart = "v3.1.0"
itext = "5.5.10"

[libraries]
room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }
lifecycle-viewmodel = { group = "androidx.lifecycle", name = "lifecycle-viewmodel", version.ref = "lifecycle" }
lifecycle-livedata = { group = "androidx.lifecycle", name = "lifecycle-livedata", version.ref = "lifecycle" }
navigation-fragment = { group = "androidx.navigation", name = "navigation-fragment", version.ref = "navigation" }
navigation-ui = { group = "androidx.navigation", name = "navigation-ui", version.ref = "navigation" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
retrofit-gson = { group = "com.squareup.retrofit2", name = "converter-gson", version.ref = "retrofit" }
okhttp-logging = { group = "com.squareup.okhttp3", name = "logging-interceptor", version.ref = "okhttp" }
mpandroidchart = { group = "com.github.PhilJay", name = "MPAndroidChart", version.ref = "mpandroidchart" }
itext = { group = "com.itextpdf", name = "itextg", version.ref = "itext" }
```
