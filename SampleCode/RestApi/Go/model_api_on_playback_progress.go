/*
 * Emby Server REST API (BETA)
 *
 * Explore the Emby Server API
 *
 */
package embyclient
import (
	"time"
)

type ApiOnPlaybackProgress struct {
	PlaylistIndex int32 `json:"PlaylistIndex,omitempty"`
	PlaylistLength int32 `json:"PlaylistLength,omitempty"`
	Shuffle bool `json:"Shuffle,omitempty"`
	SleepTimerMode *SleepTimerMode `json:"SleepTimerMode,omitempty"`
	SleepTimerEndTime time.Time `json:"SleepTimerEndTime,omitempty"`
	AspectRatio string `json:"AspectRatio,omitempty"`
	CustomZoom float64 `json:"CustomZoom,omitempty"`
	EventName *ProgressEvent `json:"EventName,omitempty"`
}
