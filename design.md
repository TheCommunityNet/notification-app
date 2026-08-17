# ComNet - Community Network Broadcaster

## Overview

ComNet (CommunityNet) is an Android application that acts as a community broadcaster and UnifiedPush distributor. It maintains a persistent foreground service with a Phoenix WebSocket connection to deliver real-time notifications and forward them to other apps via UnifiedPush.

**Platform**: Android (Min SDK 24, Target SDK 36)
**Architecture**: Clean Architecture + MVVM
**UI Framework**: Jetpack Compose with Material Design 3
**Key Features**:
- Real-time notification broadcasting via WebSocket
- Community voucher/package management
- Referral system
- Multi-language support (Myanmar + English)
- Permission management alerts

---

## Design System

### Color Palette

#### Primary Colors
| Name | Hex | Usage |
|------|-----|-------|
| Primary (Golden Yellow) | `#F9B541` | Brand color, buttons, accents, card shadows |
| Background | `#FDFCFB` | Main app background |
| Surface | `#FDFCFB` | Card backgrounds, surfaces |

#### Semantic Colors
| Name | Hex | Usage |
|------|-----|-------|
| Error/Alert Red | `#FA2B38` | Permission alerts, error states |
| Error Dark | `#D32F2F` | Error banners, error text backgrounds |
| Error Light | `#E53935` | Error text, input error states |
| Success Green | `#2E7D32` | Success messages |

#### Neutral Colors
| Name | Hex | Usage |
|------|-----|-------|
| Border | `#E8E5E1` (50% opacity) | Dividers, borders |
| Text Primary | `#000000` | Primary text |
| Text Secondary | `#000000` (50% opacity) | Secondary text, hints |
| Text Tertiary | `#000000` (87% opacity) | Placeholder text |
| White | `#FFFFFF` | Card backgrounds, text on dark |

#### Gradient Colors (Package Card)
| Name | Hex | Usage |
|------|-----|-------|
| Gradient Start | `#CCF9B541` (80% opacity) | Top-left of card |
| Gradient End | `#FFF9B541` (100% opacity) | Bottom-right of card |
| Decorative Circle 1 | `#33FFFFFF` (20% opacity) | Background decoration |
| Decorative Circle 2 | `#1AFFFFFF` (10% opacity) | Background decoration |

#### Shadow Colors
| Name | Hex | Usage |
|------|-----|-------|
| Primary Shadow | `#66F9B541` (40% opacity) | Card drop shadows |
| Error Shadow | `#FFB71C1C` | Error banner shadows |

### Typography

#### Font Families
1. **Inter Font Family** - Used for English and numeric text
   - Weights: Thin, ExtraLight, Light, Regular, Medium, SemiBold, Bold, ExtraBold, Black

2. **Noto Sans Myanmar** - Used for Myanmar/Burmese text
   - Weights: Thin, ExtraLight, Light, Regular, Medium, SemiBold, Bold, ExtraBold, Black

#### Type Scale
| Style | Size | Weight | Line Height | Letter Spacing | Usage |
|-------|------|--------|-------------|----------------|-------|
| Title Large | 20sp | Medium | 28sp | 1.25sp | Package names, headers |
| Body Large | 16sp | Medium | - | - | Card titles, usernames |
| Body Medium | 14sp | Regular | - | 1.25sp | Button labels, descriptions |
| Body Small | 12sp | Regular | 20sp | - | Error details, secondary info |
| Caption | 12sp | Regular | - | 1.25sp | Version numbers, device ID |
| Label | 12sp | Regular | - | 1.25sp | Input placeholders, section headers |

### Spacing & Layout

#### Spacing Scale
| Token | Value | Usage |
|-------|-------|-------|
| xs | 4dp | Tight spacing |
| sm | 8dp | Standard element spacing |
| md | 12dp | Card internal padding, button padding |
| lg | 16dp | Section spacing, card external padding |
| xl | 20dp | Large card internal padding |

#### Border Radius
| Token | Value | Usage |
|-------|-------|-------|
| sm | 8dp | Buttons, text fields |
| md | 12dp | Cards, alerts |
| lg | 18dp | Main feature cards |
| full | 90dp | Circular decorations |

#### Elevation & Shadows
- **Standard Card Shadow**: 3dp elevation, Primary color tint
- **Feature Card Shadow**: Custom drop shadow with 30dp radius, -10dp spread, 10dp Y offset
- **Error Banner Shadow**: 3dp elevation, red spot color

---

## Components

### 1. User Profile Card

**Location**: Top of Home Screen
**Purpose**: Display device ID and authentication status

**Layout**:
- Full-width card with 16dp horizontal padding
- Row layout: User info (left, weight 1) | Divider | Action button (right)
- Height: Intrinsic (wrap content)
- Internal padding: 20dp start, 8dp end, 8dp top/bottom

**Visual Style**:
- Background: White
- Shadow: 3dp with Primary color (#F9B541) tint
- Border radius: 12dp
- Divider: 1dp, Border color (#E8E5E1 at 50% opacity)

**Content States**:

| State | Username Label | Action Button |
|-------|----------------|---------------|
| Logged Out | "ကျေးဇူးပြု၍ အကောင့်ဝင်ပါ" (Please log in) | "ဝင်မယ်" (Login) |
| Loading | "Logging In" | Disabled |
| Logged In | User's preferredUsername | "ထွက်မယ်" (Logout) |

**Sub-elements**:
- Username: 16sp, Medium weight
- Device ID: 12sp, 50% opacity black

---

### 2. Package Card (Voucher Card)

**Location**: Below User Profile Card
**Purpose**: Display and activate internet vouchers
**Aspect Ratio**: 16:10

**Layout**:
- Full-width with 16dp horizontal padding
- Internal padding: 20dp all sides
- ConstraintLayout with 4 zones:
  - Top-left: Header + Package name
  - Bottom-left: Timer/Countdown
  - Bottom-right: Activate button (overflows slightly)

**Visual Style**:
- Background: Linear gradient from #CCF9B541 (top-left) to #FFF9B541 (bottom-right)
- Border radius: 18dp
- Drop shadow: 30dp radius, -10dp spread, 10dp Y offset, Primary color 40% opacity
- Decorative circles (positioned absolute):
  - Top-right: 180dp circle, 20% opacity white, offset (45, -45)dp
  - Bottom-left: 180dp circle, 10% opacity white, offset (-32, 64)dp

**Content States**:

| State | Package Name Display | Action Area |
|-------|----------------------|-------------|
| No Active Voucher | "မရှိသေးပါ" (Not available) | Voucher input field + Activate button |
| Loading | "Loading" | Loading indicator |
| Active Voucher | Voucher name | Countdown timer |
| Error | "လုပ်ဆောင်မှုမအောင်မြင်ပါ" | Retry button |

**Input Field** (when no active voucher):
- Height: 62dp
- Placeholder: "အင်တာနက်ကုဒ်ထည့်ရန်" (Enter internet code)
- Max length: 8 characters
- Auto-lowercase input
- Shape: 8dp radius
- Colors:
  - Unfocused indicator: White 85% opacity
  - Focused indicator: White 100%
  - Cursor: White
  - Text: White

**Activate Button**:
- Height: 32dp
- Content padding: 12dp horizontal
- Text: "ကုဒ်ထည့်မယ်" (Add code) + Arrow icon (14dp)
- Loading state: "ကုဒ်ထည့်နေသည်" (Adding code...)

**Timer Display** (when active):
- Format: "{days}ရက် {hours}နာရီ {minutes}မိနစ် {seconds}စက္ကန့်"
- Text: 18sp, White, 1.25sp letter spacing
- Counts down in real-time

---

### 3. Refer Card (Referral Card)

**Location**: Below Package Card (only when logged in)
**Purpose**: Allow users to enter referral codes

**Layout**:
- Full-width with 16dp horizontal padding
- Column layout with vertical spacing
- Internal padding: 16dp all sides

**Visual Style**:
- Background: White
- Shadow: 3dp with Primary color tint
- Border radius: 12dp

**Content**:
- Title: "ရည်ညွှန်းသူရှိပါသလား?" (Do you have a referrer?)
- Title style: 16sp, Medium weight
- Spacing: 8dp below title

**Input Field**:
- Full width
- Placeholder: "ရည်ညွှန်းသူ username" (Referrer username)
- Shape: 8dp radius
- Single line

**Submit Button**:
- Full width
- Text: "တင်သွင်းမည်" (Submit) / "တင်သွင်းနေသည်" (Submitting...)
- Shape: 8dp radius
- Loading state shows CircularProgressIndicator (20dp)

**Feedback States**:
- Success: "တင်သွင်းပြီးပါပြီ" (Submitted) - Green text (#2E7D32)
- Error: Error message - Red text

---

### 4. Permission Alert Bars

**Location**: Top of screen (stacked if multiple)
**Purpose**: Request critical system permissions

**Layout**:
- Full-width, no horizontal padding
- Height: Wrap content with 8dp vertical padding
- Row: Message (left, weight 1) | Enable button (right)

**Visual Style**:
- Background: #FA2B38 (Alert Red)
- Text color: White
- Button: Outlined, white border 1dp, white text

**Alert Types**:

| Alert | Message | Action |
|-------|---------|--------|
| Notification | "Please enable notification permission" | Opens permission dialog or settings |
| Alarm | "Please enable alarm permission" | Opens alarm settings |
| Battery | "Please enable battery permission" | Opens battery optimization settings |

**Button Style**:
- Height: 34dp
- Content padding: 12dp horizontal
- Text: "Enable"
- Max lines: 1

---

### 5. Error Banner

**Location**: Below relevant card (Package card or Profile section)
**Purpose**: Display error messages

**Layout**:
- Full-width with 16dp horizontal padding
- Internal padding: 16dp all sides

**Visual Style**:
- Background: #D32F2F
- Shadow: 3dp with red spot color (#B71C1C)
- Border radius: 12dp
- Text: White

---

### 6. Notification Dialog

**Location**: Full-screen dialog overlay
**Purpose**: Display cached notification messages in a pager

**Layout**:
- Dialog width: 90% of screen
- Dialog height: 70% of screen
- Border radius: 16dp
- Elevation: 8dp

**Content Structure**:
- Header area: Page indicator "{current} / {total}"
- Main area: HorizontalPager with message cards
- Footer area: Navigation buttons (Previous, Close, Next)

**Message Card**:
- Vertical scroll enabled
- Title: Material theme titleMedium
- Timestamp: "yyyy-MM-dd HH:mm:ss" format, bodySmall, secondary color
- Content: bodyLarge
- Spacing: 12dp between sections

---

### 7. Theme Text Component

**Purpose**: Unified text component supporting mixed Myanmar/English content

**Features**:
- Automatically detects Myanmar Unicode characters
- Applies appropriate font family (Noto Sans Myanmar for Burmese, Inter for Latin)
- Supports all standard Text composable parameters

---

## Screens

### Home Screen

**Structure** (top to bottom):
1. **Permission Alerts** (0-3 bars, conditional)
2. **Spacer** (16dp)
3. **User Profile Card**
4. **Spacer** (16dp)
5. **Error Banner** (if auth error, conditional)
6. **Spacer** (16dp, if error shown)
7. **Package Card** (if logged in)
8. **Spacer** (16dp, if logged in)
9. **Refer Card** (if logged in)
10. **Spacer** (weight 1 - pushes footer down)
11. **Footer Row** (Log sync button, right-aligned)
12. **App Version** (centered, bottom)

**Footer Elements**:
- Log Sync Button: "မှတ်တမ်းပို့ပါ" (Send logs) - 12sp, 50% opacity
- Version: "v{versionName}" - 12sp, Medium weight, 1.25sp letter spacing

**Background**:
- Color: #FDFCFB (off-white)

---

## Icons

| Icon | File | Usage |
|------|------|-------|
| Arrow Right | `ic_move_right.xml` | Activate button |
| User | `ic_user.xml` | Profile |
| Home | `ic_home.xml` | Navigation |
| Logo | `ic_logo.xml` | Branding |

---

## Interactions & States

### Button States
| State | Visual Treatment |
|-------|------------------|
| Default | Primary styling |
| Pressed | Standard Material ripple |
| Disabled | 65% opacity white text |
| Loading | Shows progress indicator + loading text |

### Input Field States
| State | Visual Treatment |
|-------|------------------|
| Unfocused | Indicator at 85% opacity |
| Focused | Solid indicator |
| Error | Red indicator (#E53935) |
| Disabled | 65% opacity text |

### Card States
| State | Visual Treatment |
|-------|------------------|
| Default | Standard shadow |
| Error | Error banner below |
| Loading | Content replaced with loading text |

---

## Responsive Behavior

- Minimum width support: 320dp
- Cards use fillMaxWidth with 16dp horizontal margins
- Text scales appropriately with system settings
- Myanmar text uses larger line heights for proper rendering

---

## Accessibility

- Touch targets minimum 48dp
- Color contrast meets WCAG AA standards
- Error states use both color and text indicators
- Permission alerts are visually prominent
- All interactive elements have clear visual feedback
