/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type BulkMetadataEditorField struct {
	Name string `json:"Name,omitempty"`
	// The initial scalar field value. Omitted from the response when values are mixed or all values are null.
	Value *interface{} `json:"Value,omitempty"`
	// The entries present on every selected item, in the first item's order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero.
	Items []NameLongIdPair `json:"Items,omitempty"`
	// Whether every selected item has the same value for this field, including a shared null value.
	HasSameValue bool `json:"HasSameValue,omitempty"`
}
