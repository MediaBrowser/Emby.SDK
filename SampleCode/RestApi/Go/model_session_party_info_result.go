/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type SessionPartyInfoResult struct {
	SessionId string `json:"SessionId,omitempty"`
	PartyInfo *SessionPartyInfo `json:"PartyInfo,omitempty"`
}
