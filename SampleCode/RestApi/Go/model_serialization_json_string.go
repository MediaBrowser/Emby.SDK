/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

// Class holding a string that will be transparently parsed or emitted when serialising from or to JSON.  
type SerializationJsonString struct {
	Json string `json:"Json,omitempty"`
}
