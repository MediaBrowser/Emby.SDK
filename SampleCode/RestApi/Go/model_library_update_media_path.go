/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type LibraryUpdateMediaPath struct {
	Id string `json:"Id,omitempty"`
	OriginalPath string `json:"OriginalPath,omitempty"`
	PathInfo *MediaPathInfo `json:"PathInfo,omitempty"`
}
