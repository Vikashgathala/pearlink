# 🍐 PearLink — Linux ↔ Android Device Linking System

A comprehensive, open-source alternative to Microsoft Phone Link, built natively for Linux with more features.

## Features

| Feature | Description |
|---------|------------|
| 📁 **File Sharing** | Mount phone storage as a FUSE filesystem. Browse from Nautilus/Files. |
| 🔔 **Notifications** | Mirror phone notifications on your Linux desktop. Reply inline. |
| 📞 **Calls** | Answer/reject calls from Linux. Audio routed via PipeWire/PulseAudio. |
| 📋 **Clipboard** | Bidirectional clipboard sync (text + images). Wayland + X11. |
| 📱 **Screen Mirror** | Mirror your phone screen to a GTK4 window. Touch input injection. |
| 💻 **SSH Terminal** | Full SSH terminal on your phone connecting to your Linux PC. |
| 🔋 **Battery** | Real-time battery monitoring in GNOME top bar via shell extension. |
| 🛡️ **Security** | mTLS encrypted gRPC. Certificate pinning. WireGuard VPN tunnel. |

## Architecture

```
┌──────────┐    gRPC/mTLS     ┌──────────────┐
│ Android  │ ◄───────────────► │  Linux       │
│ App      │    WireGuard      │  Daemon      │
│          │ ◄───────────────► │  (pearlinkd) │
└──────────┘                   └──────────────┘
     │                               │
     │ Notifications                 │ D-Bus
     │ Calls                         │ FUSE
     │ Battery                       │ mDNS
     │ Files                         │ PipeWire
     │ Clipboard                     │ GTK4
     │ Screen                        │
     └───────────────────────────────┘
```

## Project Structure

```
pearlink/
├── proto/                    # Shared protobuf definitions (8 .proto files)
├── linuxcode/                # Rust workspace
│   ├── pearlink-daemon/      # Core daemon (gRPC server, all features)
│   ├── pearlink-cli/         # CLI client (pearlink command)
│   ├── pearlink-gnome-ext/   # GNOME Shell extension (battery indicator)
│   ├── systemd/              # systemd service unit
│   ├── debian/               # Debian packaging
│   └── scripts/              # Setup scripts (firewall, SSH, WireGuard, deps)
└── android/                  # Android Studio project
    └── app/
        └── src/main/
            ├── kotlin/com/pearlink/app/
            │   ├── di/           # Hilt dependency injection
            │   ├── data/         # Models, repositories, gRPC client
            │   ├── domain/       # Use cases
            │   ├── service/      # Foreground, notification, call services
            │   ├── receiver/     # Boot, battery, network receivers
            │   └── ui/           # Jetpack Compose screens + theme
            ├── proto/            # Protobuf definitions (copied)
            └── res/              # Android resources
```

## Getting Started

### Linux Setup

```bash
# 1. Install dependencies
cd pearlink/linuxcode
bash scripts/install-deps.sh

# 2. Build
cargo build --release

# 3. Install
sudo cp target/release/pearlinkd /usr/bin/
sudo cp target/release/pearlink /usr/bin/

# 4. Setup (generates certificates, database, config)
pearlink setup

# 5. Start pairing (shows QR code in terminal)
pearlink pair
```

### Android Setup

1. Open `pearlink/android/` in Android Studio
2. Sync Gradle
3. Run on device
4. Follow the onboarding flow
5. Scan the QR code shown by `pearlink pair`

### Quick Commands

```bash
pearlink status    # Show connection status
pearlink pair      # Start pairing
pearlink start     # Start daemon
pearlink stop      # Stop daemon
pearlink logs -f   # Follow daemon logs
pearlink info      # System information
pearlink unlink    # Remove paired device
```

## Technology Stack

### Linux
- **Language:** Rust
- **gRPC:** Tonic
- **Async:** Tokio
- **TLS:** rustls + rcgen
- **Filesystem:** FUSE (fuser)
- **Desktop:** D-Bus (zbus), GTK4
- **Audio:** PipeWire/PulseAudio
- **Discovery:** mDNS (mdns-sd)
- **Database:** SQLite (rusqlite)

### Android
- **Language:** Kotlin
- **UI:** Jetpack Compose + Material3
- **DI:** Hilt/Dagger
- **gRPC:** grpc-kotlin + protobuf-lite
- **Camera:** CameraX + ML Kit (QR scanning)
- **Architecture:** MVVM + Clean Architecture

## Security

- **mTLS:** All gRPC communication uses mutual TLS with certificate pinning
- **Pairing:** One-time auth token + certificate exchange via QR code
- **WireGuard:** Optional VPN tunnel for internet-based connections
- **Android Keystore:** Client keys stored in hardware-backed keystore

## License

GPL-3.0
