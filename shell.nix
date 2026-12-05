{ pkgs ? import <nixpkgs> {} }:

pkgs.mkShell {
  packages = [
    pkgs.temurin-bin-25
    pkgs.gradle
  ];

  LD_LIBRARY_PATH = pkgs.lib.makeLibraryPath [
    pkgs.libX11
    pkgs.libXcursor
    pkgs.libXrandr
    pkgs.libXxf86vm
    pkgs.libXi
    pkgs.libXext
    pkgs.libGL
    pkgs.libxkbcommon
    pkgs.wayland
    #pkgs.flite      # stinky narration library (ew)

    # audio libraries or wtv
    pkgs.openal
    pkgs.alsa-lib
    pkgs.libpulseaudio
    pkgs.pipewire
  ];
}

