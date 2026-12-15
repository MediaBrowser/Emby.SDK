/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient
// MetadataFields : Enum MetadataFields  
type MetadataFields string

// List of MetadataFields
const (
	CAST_MetadataFields MetadataFields = "Cast"
	GENRES_MetadataFields MetadataFields = "Genres"
	PRODUCTION_LOCATIONS_MetadataFields MetadataFields = "ProductionLocations"
	STUDIOS_MetadataFields MetadataFields = "Studios"
	TAGS_MetadataFields MetadataFields = "Tags"
	NAME_MetadataFields MetadataFields = "Name"
	OVERVIEW_MetadataFields MetadataFields = "Overview"
	RUNTIME_MetadataFields MetadataFields = "Runtime"
	OFFICIAL_RATING_MetadataFields MetadataFields = "OfficialRating"
	COLLECTIONS_MetadataFields MetadataFields = "Collections"
	CHANNEL_NUMBER_MetadataFields MetadataFields = "ChannelNumber"
	SORT_NAME_MetadataFields MetadataFields = "SortName"
	ORIGINAL_TITLE_MetadataFields MetadataFields = "OriginalTitle"
	SORT_INDEX_NUMBER_MetadataFields MetadataFields = "SortIndexNumber"
	SORT_PARENT_INDEX_NUMBER_MetadataFields MetadataFields = "SortParentIndexNumber"
	COMMUNITY_RATING_MetadataFields MetadataFields = "CommunityRating"
	CRITIC_RATING_MetadataFields MetadataFields = "CriticRating"
	TAGLINE_MetadataFields MetadataFields = "Tagline"
	COMPOSERS_MetadataFields MetadataFields = "Composers"
	ARTISTS_MetadataFields MetadataFields = "Artists"
	ALBUM_ARTISTS_MetadataFields MetadataFields = "AlbumArtists"
	PRODUCTION_YEAR_MetadataFields MetadataFields = "ProductionYear"
	PREMIERE_DATE_MetadataFields MetadataFields = "PremiereDate"
)
