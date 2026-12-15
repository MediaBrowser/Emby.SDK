/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type UpdateBulkMetadata struct {
	ItemIds string `json:"ItemIds,omitempty"`
	Fields []UpdateBulkMetadataField `json:"Fields,omitempty"`
}
