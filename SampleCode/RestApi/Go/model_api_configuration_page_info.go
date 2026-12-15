/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient

type ApiConfigurationPageInfo struct {
	Name string `json:"Name,omitempty"`
	EnableInMainMenu bool `json:"EnableInMainMenu,omitempty"`
	EnableInUserMenu bool `json:"EnableInUserMenu,omitempty"`
	EnableInLibraryMenu bool `json:"EnableInLibraryMenu,omitempty"`
	FeatureId string `json:"FeatureId,omitempty"`
	MenuSection string `json:"MenuSection,omitempty"`
	MenuIcon string `json:"MenuIcon,omitempty"`
	DisplayName string `json:"DisplayName,omitempty"`
	Order int32 `json:"Order,omitempty"`
	ConfigurationPageType *PluginsConfigurationPageType `json:"ConfigurationPageType,omitempty"`
	PluginId string `json:"PluginId,omitempty"`
	Href string `json:"Href,omitempty"`
	NavMenuId string `json:"NavMenuId,omitempty"`
	Plugin *CommonPluginsIPlugin `json:"Plugin,omitempty"`
	Translations []string `json:"Translations,omitempty"`
}
