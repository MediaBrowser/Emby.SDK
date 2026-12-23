/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type DevicesPremiereDeviceInfo struct {
	TotalCount int32 `json:"TotalCount,omitempty"`
	UnmatchedCount int32 `json:"UnmatchedCount,omitempty"`
	DeviceIds []string `json:"DeviceIds,omitempty"`
	UnlockedDeviceIds []string `json:"UnlockedDeviceIds,omitempty"`
}
