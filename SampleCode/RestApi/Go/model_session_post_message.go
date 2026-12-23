/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type SessionPostMessage struct {
	PartyId string `json:"PartyId,omitempty"`
	Message string `json:"Message,omitempty"`
}
