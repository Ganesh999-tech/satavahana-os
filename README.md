# Satavahana Core OS 1.0 (Gayatri)

Custom Yocto Linux distribution built for the **NVIDIA Jetson Orin Nano (NVMe)** using `meta-tegra` / `tegra-demo-distro` as a base.

- **Builder:** Ganesh Yerramsetti
- **Target:** Jetson Orin Nano Developer Kit (8 GB, NVMe)
- **Base Image:** `demo-image-weston`
- **Desktop Stack:** Xorg + XFCE (`xfwm4`, `xfce4-panel`, `xfce4-terminal`) + `matchbox-keyboard` + `links -g`

## Key Fixes Applied

1. **Avoided `webkitgtk` build failures**
   - Used `links -g` (X11 graphics mode) as a lightweight browser instead of `webkitgtk`.

2. **Resolved Wayland / X11 conflicts (`libwnck` crash)**
   - Because `demo-image-weston` defaults GTK/GDK applications to Wayland, `xfce4-session`, `xfwm4`, and `xfce4-panel` exited immediately under Xorg.
   - Forced X11 explicitly in `/usr/local/bin/satavahana-desktop.sh`:
     - `export GDK_BACKEND=x11`
     - `export QT_QPA_PLATFORM=xcb`
     - `export CLUTTER_BACKEND=x11`
     - `export DISPLAY=:0`

3. **Fixed `xserver-nodm` boot loop (`start-limit-hit`)**
   - Bypassed `xfce4-session` and pointed `/etc/X11/Xsession` to `/usr/local/bin/satavahana-desktop.sh`.
   - Masked `weston.service` (`systemctl mask --now weston`) so Weston on `tty7` does not hijack the display from Xorg on `tty2`.
   - Added a 2-second startup delay before launching `matchbox-keyboard` so it does not race `xfwm4` and end up scaled down or hidden behind other windows.
   - Disabled `/etc/X11/Xsession.d/80matchboxkeyboard.sh` to avoid duplicate instances.

## Flashing & Verification

- Build custom layer and image: `bitbake -c cleansstate satavahana-branding && bitbake demo-image-weston`
- On target after boot: `systemctl status xserver-nodm --no-pager` and `neofetch`

## Screenshots & Hardware Setup

### XFCE Desktop & On-Screen Keyboard
![Satavahana OS XFCE Desktop with matchbox-keyboard](images/test01.jpeg)

### Jetson Orin Nano Boot / Neofetch Verification
![Jetson Orin Nano running Satavahana OS](images/test02.jpeg)

### Terminal Branding Output
![Satavahana OS terminal output](images/test03.png)
