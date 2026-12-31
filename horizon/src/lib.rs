//! F5 Two-State for Horizon.
//!
//! Vanilla F5 cycles the camera: first person -> third person behind -> third person in front.
//! This mod skips the front-facing view, so F5 only switches between first person and
//! third person (back).

use mod_api::{CameraType, CameraTypeCycleEvent, ClientHost, Hooks};

#[derive(Default)]
struct Mod;

#[mod_api::horizon_mod]
impl Hooks for Mod {
    /// `key.togglePerspective` (F5) asks which camera type to switch to next.
    /// When vanilla would go to the front-facing view, go straight back to first person instead.
    fn camera_type_cycle(&self, _host: &mut dyn ClientHost, event: &mut CameraTypeCycleEvent<'_>) {
        if *event.next == CameraType::ThirdPersonFront {
            *event.next = CameraType::FirstPerson;
        }
    }
}
