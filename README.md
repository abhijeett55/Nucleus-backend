# Nucleus — Browser-Based Code Editor & Online IDE

<p align="center">
  <img src="https://img.shields.io/badge/Status-Active%20Development-brightgreen?style=for-the-badge" />
  <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/React-19-61DAFB?style=for-the-badge&logo=react&logoColor=black" />
  <img src="https://img.shields.io/badge/TypeScript-5-3178C6?style=for-the-badge&logo=typescript&logoColor=white" />
  <img src="https://img.shields.io/badge/Vite-7-646CFF?style=for-the-badge&logo=vite&logoColor=white" />
</p>

<p align="center">
  <a href="#-features">Features</a> •
  <a href="#-tech-stack">Tech Stack</a> •
  <a href="#-getting-started">Getting Started</a> •
  <a href="#-architecture">Architecture</a> •
  <a href="#-roadmap">Roadmap</a> •
  <a href="#-contributing">Contributing</a>
</p>

---

## 🌟 About Nucleus

**Nucleus** is an open-source, browser-based development environment designed to make coding accessible, fast, and collaborative.

It provides a complete coding workspace directly in your browser. No complicated installations, local configurations, or development environment setup required.

Simply open Nucleus, create a project, and start coding.

Nucleus aims to bring the essential capabilities of a modern IDE into a lightweight web application, combining a powerful code editor, virtual file system, live preview, and project-sharing capabilities.

### 🎯 Built For

- **Developers:** Quickly prototype ideas and experiment with code.
- **Students & Learners:** Practice programming without configuring a local environment.
- **Interview Preparation:** Write and test code in an accessible online workspace.
- **Educators:** Share editable coding projects with students.
- **Open-Source Community:** Build, extend, and contribute to an accessible development environment.

---

## ✨ Features

### 📝 Code Editor

- CodeMirror 6-powered editor with syntax highlighting.
- Support for JavaScript, TypeScript, HTML, CSS, JSON, and Markdown.
- Virtual file and folder management.
- Create, rename, and delete files and directories.
- Multi-tab editing with instant file switching.
- Undo and redo functionality.
- Find and replace.
- Bracket matching and automatic indentation.
- Dark and light themes.
- Keyboard shortcuts for common editing operations.

### ⚡ Runtime & Execution

- Live HTML, CSS, and JavaScript preview.
- Sandboxed iframe execution environment.
- Console output capture and display.
- ES module support through import maps.
- CDN-based framework support, including React and Vue.
- Automatic project persistence.

### 🔗 Project Sharing

- Generate shareable project links.
- Public read-only project views.
- Fork shared projects into personal workspaces.
- Export complete projects as ZIP archives.
- Download individual project files.

### 🔐 Authentication & Accounts

- Email and password registration.
- Secure login and form validation.
- Password strength indicator.
- OAuth authentication with GitHub and Google.
- JWT-based authentication.
- Automatic session handling.
- Password reset through email links.
- Personal dashboard.
- Project history and account management.

### 💾 Project Management

- Persistent virtual file system.
- Automatic saving of project changes.
- Organized project workspaces.
- Recently accessed projects.
- Project-level file management.

---

## 🛠️ Tech Stack

Nucleus is built using a modern frontend ecosystem with a separate backend API.

| Layer | Technology |
|---|---|
| Frontend Framework | React 19 |
| Programming Language | TypeScript |
| Build Tool | Vite |
| Routing | React Router v7 |
| Code Editor | CodeMirror 6 |
| State Management | Zustand, React Context |
| Styling | CSS3, CSS Custom Properties |
| API Communication | REST APIs |
| Authentication | JWT, OAuth 2.0 |
| Backend | Node.js, Express.js |
| Database | PostgreSQL |
| Development Tools | Git, npm, ESLint |

### Technology Highlights

- **React + TypeScript:** Component-driven architecture with type safety.
- **CodeMirror 6:** Extensible code-editing experience.
- **Zustand:** Lightweight state management for project and editor state.
- **PostgreSQL:** Persistent storage for users and project metadata.
- **JWT + OAuth:** Authentication and authorization workflows.
- **Vite:** Fast development server and optimized production builds.

---

## 📸 Screenshots

Screenshots of the application will be added as development progresses.

| Authentication | Dashboard | Code Editor |
|---|---|---|
| Login & Signup | Project Management | Development Workspace |
| `Coming Soon` | `Coming Soon` | `Coming Soon` |

Add application screenshots inside:

```text
docs/
└── screenshots/
    ├── authentication.png
    ├── dashboard.png
    └── editor.png
```

---

## 🚀 Getting Started

Follow these instructions to run the Nucleus frontend locally.

### Prerequisites

Make sure you have the following installed:

- [Node.js](https://nodejs.org/) >= 20.0
- npm >= 10
- Git
- A running Nucleus backend API

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/nucleus.git
cd nucleus
```

### 2. Install Dependencies

```bash
npm install
```

### 3. Configure Environment Variables

Create a `.env` file in the project root.

```bash
cp .env.example .env
```

Configure the required environment variables:

```env
VITE_API_URL=http://localhost:4000/api

VITE_OAUTH_REDIRECT_URI=http://localhost:5173/auth/callback

VITE_ENABLE_COLLAB=false
VITE_ENABLE_PREVIEW=true
```

**Important:** All variables prefixed with `VITE_` are exposed to the browser. Never store API secrets, database credentials, OAuth client secrets, or private keys in frontend environment variables.

### 4. Start the Development Server

```bash
npm run dev
```

Open the application:

```text
http://localhost:5173
```

### 5. Build for Production

```bash
npm run build
```

---

## ⚙️ Environment Variables

| Variable | Description | Default |
|---|---|---|
| `VITE_API_URL` | Backend API base URL | `http://localhost:4000/api` |
| `VITE_OAUTH_REDIRECT_URI` | OAuth callback URL | `http://localhost:5173/auth/callback` |
| `VITE_ENABLE_COLLAB` | Enables collaboration features | `false` |
| `VITE_ENABLE_PREVIEW` | Enables live preview | `true` |

### OAuth Configuration

Register the following callback URL with the respective OAuth providers:

```text
http://localhost:5173/auth/callback
```

Supported providers:

- GitHub OAuth
- Google OAuth

The production callback URL must also be registered with each provider.

---

## 🏗️ Architecture

Nucleus follows a modular frontend architecture that separates authentication, editor functionality, project management, and API communication.

### High-Level Architecture

```text
                  ┌──────────────────────┐
                  │       Nucleus        │
                  │     React + Vite     │
                  └──────────┬───────────┘
                             │
                  ┌──────────▼───────────┐
                  │      React Router   │
                  └──────────┬───────────┘
                             │
              ┌──────────────┴──────────────┐
              │                             │
     ┌────────▼────────┐          ┌─────────▼────────┐
     │ Authentication  │          │  IDE Workspace   │
     │  JWT / OAuth    │          │  CodeMirror 6    │
     └────────┬────────┘          └─────────┬────────┘
              │                             │
              └──────────────┬──────────────┘
                             │
                    ┌────────▼────────┐
                    │   REST API      │
                    │ Axios / Fetch   │
                    └────────┬────────┘
                             │
                    ┌────────▼────────┐
                    │  Express Server │
                    └────────┬────────┘
                             │
                    ┌────────▼────────┐
                    │   PostgreSQL    │
                    └─────────────────┘
```

### Project Structure

```text
nucleus/
│
├── public/
│   └── favicon.svg
│
├── src/
│   ├── api/
│   │   └── authApi.ts
│   │
│   ├── assets/
│   │
│   ├── components/
│   │   ├── login/
│   │   │   ├── LoginForm.tsx
│   │   │   ├── SignForm.tsx
│   │   │   ├── PasswordInput.tsx
│   │   │   └── OAuthButtons.tsx
│   │   │
│   │   └── editor/
│   │
│   ├── hooks/
│   │   └── useAuth.tsx
│   │
│   ├── pages/
│   │   ├── LoginPage.tsx
│   │   ├── SignPage.tsx
│   │   ├── OAuthCallback.tsx
│   │   └── DashboardPage.tsx
│   │
│   ├── styles/
│   │   ├── app.css
│   │   └── auth.css
│   │
│   ├── types/
│   │   └── auth.ts
│   │
│   ├── validation/
│   │   └── validations.ts
│   │
│   ├── App.tsx
│   └── main.tsx
│
├── docs/
│   └── screenshots/
│
├── .env.example
├── .eslintrc.cjs
├── index.html
├── package.json
├── tsconfig.json
└── vite.config.ts
```

---

## 🔐 Authentication Flow

Nucleus supports email/password authentication and third-party OAuth authentication.

### Email & Password Authentication

```text
LoginForm
    │
    ▼
loginRequest({ email, password })
    │
    ▼
Backend Authentication API
    │
    ▼
{ token, user }
    │
    ▼
AuthContext → Store Session
    │
    ▼
Navigate to Dashboard
```

### OAuth Authentication

```text
OAuthButtons
    │
    ▼
GitHub / Google Authorization
    │
    ▼
Backend OAuth Handler
    │
    ▼
OAuth Callback
    │
    ▼
OAuthCallback Component
    │
    ▼
Process Authentication Response
    │
    ▼
Navigate to Dashboard
```

### Session Management

- JWT-based session handling.
- Authentication state managed through React Context.
- Protected routes for authenticated users.
- Session cleanup on unauthorized API responses.

**Security note:** The current implementation stores JWT tokens in localStorage. A production deployment should evaluate secure, HttpOnly, SameSite cookies and appropriate CSRF protections. Silent token refresh is planned.

---

## 📜 Available Scripts

| Command | Description |
|---|---|
| `npm run dev` | Start Vite development server |
| `npm run build` | Type-check and generate production build |
| `npm run preview` | Preview production build locally |
| `npm run lint` | Run ESLint |
| `npm run typecheck` | Run TypeScript compiler checks |

---

## 🗺️ Roadmap

Nucleus is actively evolving. The following features represent the planned development direction.

### Completed

- [x] Email and password authentication.
- [x] Form validation and password strength indicator.
- [x] GitHub OAuth integration.
- [x] Google OAuth integration.
- [x] Authentication UI with dark theme.
- [x] Dashboard foundation.

### In Progress / Planned

- [ ] Complete IDE workspace and editor integration.
- [ ] Advanced virtual file system.
- [ ] Automatic project persistence.
- [ ] Live preview and execution improvements.
- [ ] Project export and ZIP downloads.
- [ ] Public project sharing and forking.
- [ ] Real-time collaboration using Yjs and WebSockets.
- [ ] Multi-language execution support.
- [ ] Python runtime using Pyodide.
- [ ] Go execution using WebAssembly.
- [ ] Integrated browser terminal.
- [ ] Git integration with GitHub.
- [ ] AI-powered coding assistant and inline completions.
- [ ] Public project gallery.
- [ ] Silent JWT refresh.
- [ ] Mobile-optimized editor experience.

---

## 🤝 Contributing

Nucleus is an open-source project, and contributions from the community are welcome!

Whether you're fixing bugs, improving the UI, implementing new features, or suggesting architectural improvements, your contributions are valuable.

### How to Contribute

1. Fork the repository.
2. Create a new feature branch.
3. Make your changes.
4. Run linting and type checks.
5. Commit your changes.
6. Push your branch.
7. Open a Pull Request.

### Development Guidelines

- Follow the existing project architecture.
- Write clean, readable, and maintainable TypeScript.
- Use meaningful component and variable names.
- Follow the existing CSS design token system.
- Avoid hard-coded colors.
- Include screenshots for significant UI changes.
- Test your changes before submitting a PR.

### Recommended Commit Convention

```text
feat: add virtual file system
fix: resolve editor state synchronization
docs: update installation guide
refactor: improve authentication flow
style: improve dashboard responsiveness
chore: update dependencies
```

### Before Submitting a Pull Request

```bash
npm run lint
npm run typecheck
npm run build
```

For major changes, consider opening an issue first to discuss the implementation approach.

---

## 💡 Future Vision

The long-term goal of Nucleus is to evolve beyond a browser-based text editor into a complete cloud development environment.

Some of the areas we aim to explore include:

- Cloud-based development workspaces.
- Isolated and secure code execution.
- Real-time collaborative programming.
- AI-assisted development workflows.
- Integrated version control.
- Extensible runtime environments.

The focus is to make development more accessible without sacrificing the capabilities developers expect from modern tools.

---

## 📄 License

This project is licensed under the **MIT License**.

See the [LICENSE](LICENSE) file for more information.

---

## ⭐ Support the Project

If you find Nucleus useful:

- Give the repository a ⭐ Star.
- Fork the project.
- Report bugs and suggest improvements.
- Contribute new features.
- Share Nucleus with other developers.

Every contribution helps make Nucleus better.

<p align="center">
  **Built with ❤️ for developers, learners, and the open-source community.**
  <br />
  <sub>© 2026 Nucleus Contributors · MIT License</sub>
</p>
