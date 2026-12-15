/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type BulkMetadataEditorInfo struct {
	// The fields editable for every selected item.
	Fields []BulkMetadataEditorField `json:"Fields,omitempty"`
	// The rating choices for the selected items' metadata countries.
	ParentalRatingOptions []ParentalRating `json:"ParentalRatingOptions,omitempty"`
}
