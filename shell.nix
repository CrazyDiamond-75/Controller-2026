{ pkgs ? import <nixpkgs> { } }:

pkgs.mkShell {
  packages = with pkgs; [
    jdk25 # sets JAVA_HOME, which the maven wrapper picks up
    maven
    gnumake # builds KiCoOO
    nodejs_24
    pnpm
  ];
}
