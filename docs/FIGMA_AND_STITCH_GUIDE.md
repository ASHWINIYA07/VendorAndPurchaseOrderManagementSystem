# Figma, Google Stitch & Public Prototype Guide

This folder (`docs/`) contains two ready-to-present, self-contained HTML deliverables aligned with the Spring Boot entities in this repository (`Vendor`, `Item`, `PurchaseOrder`, `OrderItem`, `Payment`, `Delivery`):

- **[`wireframes.html`](./wireframes.html)** — Low-fidelity grayscale wireframes (all 9 screens) + clickable end-to-end navigation flow diagram.
- **[`index.html`](./index.html)** — High-fidelity interactive prototype (**ProcureFlow**) with connected screens, persistent demo state (`localStorage`), vendor creation, dynamic PO creation, live order status stepper, payments, deliveries, interactive user flow map, and design system page.

---

## 1. Make the Prototype Link Public (GitHub Pages — 60 Seconds)

Because everything is inside `/docs`, you can publish a live public URL directly from this GitHub repository:

1. Commit and push the `docs/` folder to `main`:
   ```powershell
   git add docs
   git commit -m "Add low-fidelity wireframes and high-fidelity interactive prototype"
   git push origin main
   ```
2. On GitHub, open **Settings → Pages** for `ASHWINIYA07/VendorAndPurchaseOrderManagementSystem`.
3. Under **Build and deployment**:
   - **Source**: Deploy from a branch
   - **Branch**: `main` · Folder: **`/docs`**
   - Click **Save**.
4. Wait ~1 minute. Your public URLs will be:
   - **High-Fidelity Prototype**: `https://ashwiniya07.github.io/VendorAndPurchaseOrderManagementSystem/`
   - **Low-Fidelity Wireframes**: `https://ashwiniya07.github.io/VendorAndPurchaseOrderManagementSystem/wireframes.html`

> Alternative (no git push needed): drag and drop the `docs/` folder onto [Netlify Drop](https://app.netlify.com/drop) to get an instant public link.

---

## 2. Consistent Design System Tokens (Figma Variables / Styles)

| Token | Value | Usage |
| --- | --- | --- |
| `Primary / Cobalt` | `#1E40AF` | Primary CTAs, active sidebar item, links |
| `Primary / Hover` | `#1D4ED8` | Primary button hover state |
| `Primary / Tint` | `#EFF6FF` | Selected rows, avatars, info highlights |
| `Neutral / Sidebar` | `#0F172A` | Left navigation background, main headings |
| `Neutral / Background` | `#F8FAFC` | App canvas background |
| `Neutral / Surface` | `#FFFFFF` | Cards, tables, inputs, modals |
| `Neutral / Border` | `#E2E8F0` | Dividers, card borders |
| `Neutral / Text Secondary` | `#475569` | Body copy, subtitles |
| `Semantic / Success` | `#059669` (`#ECFDF5` bg) | `ACTIVE`, `PAID`, `DELIVERED`, `IN STOCK` |
| `Semantic / Warning` | `#D97706` (`#FFFBEB` bg) | `PENDING`, `SCHEDULED`, `LOW STOCK` |
| `Semantic / Info` | `#2563EB` (`#EFF6FF` bg) | `APPROVED` |
| `Semantic / Shipped` | `#7C3AED` (`#F5F3FF` bg) | `SHIPPED`, `IN TRANSIT` |
| `Semantic / Danger` | `#DC2626` (`#FEF2F2` bg) | `CANCELLED`, `FAILED`, `OUT OF STOCK` |
| **Typography** | `Inter` | Title `24px/700`, Card `16px/600`, Body `13.5px/400`, Table Header `11.5px/600 uppercase` |
| **Spacing Grid** | `4px` base | `4 / 8 / 12 / 16 / 20 / 24 / 32px`, Card padding `24px` |
| **Radius & Controls** | `8px` controls / `12px` cards | Button & input height `38px` (`32px` compact), pill badges `999px` |

---

## 3. Copy-Paste Prompts for Google Stitch (`stitch.withgoogle.com`)

Paste this **Design System Block** at the top of every prompt in Google Stitch so all generated screens stay consistent:

> **Shared Style:** Desktop B2B SaaS web app called "ProcureFlow" with a fixed 248px dark slate sidebar (`#0F172A`) listing Dashboard, Vendors, Item List, Purchase Orders, Payments, and Deliveries. Light canvas (`#F8FAFC`), crisp white cards (`#FFFFFF`, `1px solid #E2E8F0`, `12px` radius), Inter font, primary cobalt blue buttons (`#1E40AF`, `8px` radius, `38px` height), and semantic pill badges (green for Active/Paid/Delivered, amber for Pending, blue for Approved, violet for Shipped/In Transit, red for Cancelled/Failed). Currency formatted in Indian Rupees (`₹`).

### Screen Prompts

1. **Vendor List**
   - *Generate the Vendor List screen: page title "Vendors" with primary "+ Add Vendor" button, toolbar with search input and All / ACTIVE / INACTIVE segmented filter, and clean table showing Vendor avatar + name + address, Product Type tag, Email + Phone, Orders count, Status pill badge, and actions (+ PO, Edit, Delete).*
2. **Vendor Creation**
   - *Generate the Create Vendor screen: back link to Vendors, 2-column layout with form card on the left (Vendor Name, Product Type dropdown, Email, Phone, Address textarea, Status dropdown, Save & Create PO + Create Vendor buttons) and a Live Card Preview on the right showing how the vendor appears in the directory.*
3. **Item List**
   - *Generate the Item Catalog screen: title "Item Catalog" with "+ Add Item" button, search input and All / IN STOCK / LOW STOCK / OUT OF STOCK filter tabs, table with ID, Item Name + description, Unit Price (`₹`), Stock Qty, Availability badge, and Order / Edit / Delete actions.*
4. **Purchase Order Creation**
   - *Generate the Create Purchase Order screen: 2-column layout. Left side has Card 1 (Select Vendor dropdown with "+ New Vendor" link, Initial Status selector) and Card 2 (dynamic Order Line Items table with Item dropdown, Qty input, Unit Price, Subtotal, remove button, and "+ Add Line Item"). Right side has sticky Order Summary card showing vendor info, line count, total units, bold ₹ Order Total, and full-width "Submit Purchase Order" button.*
5. **Order List**
   - *Generate the Purchase Orders list screen: title "Purchase Orders" with "+ Create Purchase Order" button, toolbar with search, Vendor dropdown filter, and status tabs (All, PENDING, APPROVED, SHIPPED, DELIVERED, CANCELLED), table with PO ID, Vendor, Item count, Order Date, Total Amount (`₹`), Status badge, and View button.*
6. **Order Details (Status Update)**
   - *Generate the Order Details screen for PO #1002: header with PO ID, status pill, status dropdown, "Mark DELIVERED →" primary button, and Delete button. Below header show a 4-step horizontal lifecycle stepper (1. PENDING, 2. APPROVED, 3. SHIPPED active, 4. DELIVERED). Below that show 2-column grid: left has Order Line Items table with total row and Activity Timeline; right has Vendor Information card, Payments card with "+ Record" button, and Deliveries card with "+ Log" button.*
7. **Payments**
   - *Generate the Payments screen: title "Payments" with "+ Record Payment" button, 3 KPI cards (Total Paid ₹, Pending Settlement ₹, Transactions count), status filter tabs (All, PAID, PENDING, FAILED), and table with Payment ID, Linked PO link, Method, Date, Amount (`₹`), Status badge, and Mark Paid button.*
8. **Deliveries**
   - *Generate the Deliveries screen: title "Deliveries" with "+ Log Delivery" button, 3 KPI cards (Scheduled, In Transit, Delivered), status filter tabs, and table with Delivery ID, Tracking Reference, Linked PO link, Vendor, Date, Status badge, and inline status dropdown.*

---

## 4. Figma Prototype Wiring & Public Sharing

If you import or rebuild the screens in [Figma](https://www.figma.com), connect these interactions in **Prototype** mode:

| Source Frame | Element / Trigger | Action | Destination Frame |
| --- | --- | --- | --- |
| Sidebar (all frames) | Nav items | On click → Navigate to | Respective module frame |
| Dashboard | `+ Add Vendor` | On click → Navigate to | Vendor Creation |
| Dashboard | `+ Create PO` | On click → Navigate to | PO Creation |
| Vendor List | `+ Add Vendor` | On click → Navigate to | Vendor Creation |
| Vendor Creation | `Create Vendor` / `Cancel` | On click → Navigate to | Vendor List |
| Vendor Creation | `Save & Create PO` | On click → Navigate to | PO Creation |
| Vendor List | Row `+ PO` button | On click → Navigate to | PO Creation |
| Item List | Row `Order` button | On click → Navigate to | PO Creation |
| Order List | `+ Create Purchase Order` | On click → Navigate to | PO Creation |
| PO Creation | `Submit Purchase Order` | On click → Navigate to | Order Details |
| Order List | Any PO row / `View →` | On click → Navigate to | Order Details |
| Order Details | Status stepper / `Mark Next` | On click → Swap variant (Smart Animate) | Order Details (Updated Status) |
| Order Details | Payments `+ Record` | On click → Open overlay | Record Payment Modal |
| Order Details | Deliveries `+ Log` | On click → Open overlay | Log Delivery Modal |

### Make Figma Prototype Link Public
1. Click **Share** (top-right in Figma).
2. Change link access from *Only people invited* to **Anyone with the link → can view**.
3. Switch to **Present** (▶) mode, click **Share prototype**, and copy the public link.
