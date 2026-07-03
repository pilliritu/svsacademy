# SVS Academy Website

A clean, blue & white, mobile-friendly multi-page website for SVS Academy — built with plain HTML, CSS and JavaScript (no build tools required).

## 🚀 Run it in VS Code

1. Open this folder (`svs-academy`) in VS Code.
2. Install the **"Live Server"** extension (by Ritwick Dey) from the Extensions panel.
3. Right-click `index.html` → **"Open with Live Server"**.
4. The site opens at `http://127.0.0.1:5500/index.html` and auto-reloads on save.

(Alternatively, just double-click `index.html` to open it in a browser — everything works without a server, except the Google Maps embed/analytics which need internet access.)

## 📁 Structure

```
svs-academy/
├── index.html          Home
├── about.html           About Us (mission, vision, teachers)
├── courses.html         Courses
├── classes.html         Online & Offline timings/batch sizes
├── fees.html             Fee structure & discounts
├── testimonials.html    Student & parent reviews
├── blog.html             Study tips / exam prep / career guidance
├── contact.html         Contact form, WhatsApp, map, FAQ
├── login.html            Student login + demo dashboard
├── admin.html            Admin dashboard (demo)
├── css/style.css         Shared styles (light + dark theme)
├── js/script.js          Shared behavior (nav, dark mode, forms, FAQ)
└── images/               Add your logo/photos here
```

## ✅ Already working (front-end only, no setup needed)
- Responsive navigation with mobile hamburger menu
- Dark mode toggle (saved in browser storage)
- FAQ accordion
- WhatsApp floating button (edit the phone number in each HTML file)
- Google Maps embed (edit the address in `contact.html`)
- Demo contact/login/upload forms (show a success message, don't yet send data anywhere)
- Basic on-page SEO: title tags, meta descriptions, semantic headings

## 🔧 What needs a backend to go fully "live"
These features need a server + database (e.g. Node.js + Express + MongoDB/PostgreSQL, or Firebase) and are currently UI-only placeholders:
- **Real authentication** for Student Login & Admin Dashboard (passwords, sessions)
- **OTP verification** (currently simulated — wire to an SMS provider like Twilio/MSG91)
- **Payment integration** (UPI/card/net banking — use Razorpay/Stripe/PayU and never store card data yourself)
- **Contact form & inquiry storage** (currently just shows a success alert — connect to an API endpoint or service like Formspree/EmailJS for a quick no-backend option)
- **Email notifications** (trigger from your backend after form submission/payment)
- **Admin features**: managing students/teachers, uploading materials, viewing real inquiries, tracking real payments — all need a database
- **Google Analytics**: replace `GA_MEASUREMENT_ID` in `index.html` with your real Measurement ID

## 🎨 Customizing
- Colors: edit the CSS variables at the top of `css/style.css` (`--blue-600`, etc.)
- Logo: replace the "SV" badge text/styles in the `.logo-badge` element, or swap in an `<img>`
- Content: every page is plain HTML — edit text directly

## ♿ Accessibility & SEO notes
- Skip-to-content link on every page
- Alt text should be added once real images are added (`images/` folder)
- Add a `sitemap.xml` and `robots.txt` before deploying (simple starter versions can be generated once your final domain is known)
