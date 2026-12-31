# Disable Second Person (DSP)

A tiny Minecraft mod that removes the second-person view (the front-facing third-person camera) from the F5 perspective cycle.

Vanilla F5 cycles:

`First person → Third person (back) → Third person (front) → First person`

With DSP enabled, pressing F5 only switches between:

`First person ⇄ Third person (back)`

The front-facing "second person" view is skipped, both in singleplayer and on servers (it is a pure client-side camera change).

## Versions

- **Horizon (26.4.1, WebAssembly `.hmod`)** — in [`horizon/`](horizon/), version `1.0.2`, built against Horizon build `66610a21ef0f07dd79a9c333f58d96a10c3b4186` with Rust 1.99.1. Download `dsp-1.0.2.hmod` from the Releases page and drop it into `horizon-mods/`, then enable `mod.f5_two_state:true` in `horizon-mods.txt` (or turn it on in the launcher's Mods page).
- **Fabric (26.4.1, Java)** — in [`fabric/`](fabric/), version `1.3.4`. Includes a Mod Menu toggle ("Disable Second Person (DSP): ON/OFF"); the setting is saved in `config/f5twostate.properties`.

## How it works

- **Horizon (Rust/WASM):** implements the `camera_type_cycle` hook and rewrites `next = ThirdPersonFront` to `FirstPerson`.
- **Fabric (Java):** a small Mixin on `CameraType.cycle()` replaces a `THIRD_PERSON_FRONT` result with `FIRST_PERSON`.

Mod IDs stay `f5_two_state` (Horizon) and `f5twostate` (Fabric) for compatibility with earlier builds.

## Building

Horizon (from `horizon/`, with `cargo horizon-mod` for the pinned SDK):

```sh
cargo horizon-mod build --wasm
```

Fabric: compile `fabric/src/main/java` against the Minecraft 26.4.1 client jar, Fabric Loader and Mod Menu (Java 25), copy `fabric/src/main/resources` into the output, and package as a jar.

## License

MIT — see [LICENSE](LICENSE). Author: shengra77.
