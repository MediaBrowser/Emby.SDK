/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type ClientCapabilities struct {
	PlayableMediaTypes []string `json:"PlayableMediaTypes,omitempty"`
	SupportedCommands []string `json:"SupportedCommands,omitempty"`
	SupportsMediaControl bool `json:"SupportsMediaControl,omitempty"`
	PushToken string `json:"PushToken,omitempty"`
	PushTokenType string `json:"PushTokenType,omitempty"`
	SupportsSync bool `json:"SupportsSync,omitempty"`
	DeviceProfile *DeviceProfile `json:"DeviceProfile,omitempty"`
	IconUrl string `json:"IconUrl,omitempty"`
	AppId string `json:"AppId,omitempty"`
	AppUnlock *SerializationJsonString `json:"AppUnlock,omitempty"`
	AttestationProvider string `json:"AttestationProvider,omitempty"`
	AttestationReply *SecurityAttestationReply `json:"AttestationReply,omitempty"`
}
