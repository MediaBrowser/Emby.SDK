/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type UpdateBulkMetadataField struct {
	Name string `json:"Name,omitempty"`
	Value string `json:"Value,omitempty"`
	Items []NameLongIdPair `json:"Items,omitempty"`
	ClearExistingItems bool `json:"ClearExistingItems,omitempty"`
	RemoveItems []NameLongIdPair `json:"RemoveItems,omitempty"`
}
