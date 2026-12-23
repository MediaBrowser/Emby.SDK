/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type EntitiesItemGroupingType string

// List of Entities.ItemGroupingType
const (
	ARTISTS_EntitiesItemGroupingType EntitiesItemGroupingType = "Artists"
	ALBUM_ARTISTS_EntitiesItemGroupingType EntitiesItemGroupingType = "AlbumArtists"
	GENRES_EntitiesItemGroupingType EntitiesItemGroupingType = "Genres"
	STUDIOS_EntitiesItemGroupingType EntitiesItemGroupingType = "Studios"
	TAGS_EntitiesItemGroupingType EntitiesItemGroupingType = "Tags"
	COMPOSERS_EntitiesItemGroupingType EntitiesItemGroupingType = "Composers"
	COLLECTIONS_EntitiesItemGroupingType EntitiesItemGroupingType = "Collections"
	ALBUMS_EntitiesItemGroupingType EntitiesItemGroupingType = "Albums"
	COLLECTION_FOLDERS_EntitiesItemGroupingType EntitiesItemGroupingType = "CollectionFolders"
	LIVE_TV_SERIES_EntitiesItemGroupingType EntitiesItemGroupingType = "LiveTVSeries"
	GAME_SYSTEMS_EntitiesItemGroupingType EntitiesItemGroupingType = "GameSystems"
	PEOPLE_EntitiesItemGroupingType EntitiesItemGroupingType = "People"
)
