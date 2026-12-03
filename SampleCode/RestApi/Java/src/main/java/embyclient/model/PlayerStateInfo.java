/*
 * Emby Server REST API (BETA)
 * 
 */

package embyclient.model;

import java.util.Objects;
import java.util.Arrays;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import embyclient.model.MediaSourceInfo;
import embyclient.model.PlayMethod;
import embyclient.model.RepeatMode;
import embyclient.model.SleepTimerMode;
import embyclient.model.SubtitleEnableReason;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.IOException;
import java.time.OffsetDateTime;
/**
 * PlayerStateInfo
 */


public class PlayerStateInfo {
  @SerializedName("PositionTicks")
  private Long positionTicks = null;

  @SerializedName("CanSeek")
  private Boolean canSeek = null;

  @SerializedName("IsPaused")
  private Boolean isPaused = null;

  @SerializedName("IsMuted")
  private Boolean isMuted = null;

  @SerializedName("VolumeLevel")
  private Integer volumeLevel = null;

  @SerializedName("AudioStreamIndex")
  private Integer audioStreamIndex = null;

  @SerializedName("SubtitleStreamIndex")
  private Integer subtitleStreamIndex = null;

  @SerializedName("SubtitleEnableReason")
  private SubtitleEnableReason subtitleEnableReason = null;

  @SerializedName("MediaSourceId")
  private String mediaSourceId = null;

  @SerializedName("MediaSource")
  private MediaSourceInfo mediaSource = null;

  @SerializedName("PlayMethod")
  private PlayMethod playMethod = null;

  @SerializedName("RepeatMode")
  private RepeatMode repeatMode = null;

  @SerializedName("SleepTimerMode")
  private SleepTimerMode sleepTimerMode = null;

  @SerializedName("SleepTimerEndTime")
  private OffsetDateTime sleepTimerEndTime = null;

  @SerializedName("SubtitleOffset")
  private Integer subtitleOffset = null;

  @SerializedName("Shuffle")
  private Boolean shuffle = null;

  @SerializedName("PlaybackRate")
  private Double playbackRate = null;

  @SerializedName("AspectRatio")
  private String aspectRatio = null;

  @SerializedName("CustomZoom")
  private Double customZoom = null;

  public PlayerStateInfo positionTicks(Long positionTicks) {
    this.positionTicks = positionTicks;
    return this;
  }

   /**
   * The now playing position ticks.
   * @return positionTicks
  **/
  @Schema(description = "The now playing position ticks.")
  public Long getPositionTicks() {
    return positionTicks;
  }

  public void setPositionTicks(Long positionTicks) {
    this.positionTicks = positionTicks;
  }

  public PlayerStateInfo canSeek(Boolean canSeek) {
    this.canSeek = canSeek;
    return this;
  }

   /**
   * A value indicating whether this instance can seek.
   * @return canSeek
  **/
  @Schema(description = "A value indicating whether this instance can seek.")
  public Boolean isCanSeek() {
    return canSeek;
  }

  public void setCanSeek(Boolean canSeek) {
    this.canSeek = canSeek;
  }

  public PlayerStateInfo isPaused(Boolean isPaused) {
    this.isPaused = isPaused;
    return this;
  }

   /**
   * A value indicating whether this instance is paused.
   * @return isPaused
  **/
  @Schema(description = "A value indicating whether this instance is paused.")
  public Boolean isIsPaused() {
    return isPaused;
  }

  public void setIsPaused(Boolean isPaused) {
    this.isPaused = isPaused;
  }

  public PlayerStateInfo isMuted(Boolean isMuted) {
    this.isMuted = isMuted;
    return this;
  }

   /**
   * A value indicating whether this instance is muted.
   * @return isMuted
  **/
  @Schema(description = "A value indicating whether this instance is muted.")
  public Boolean isIsMuted() {
    return isMuted;
  }

  public void setIsMuted(Boolean isMuted) {
    this.isMuted = isMuted;
  }

  public PlayerStateInfo volumeLevel(Integer volumeLevel) {
    this.volumeLevel = volumeLevel;
    return this;
  }

   /**
   * The volume level.
   * @return volumeLevel
  **/
  @Schema(description = "The volume level.")
  public Integer getVolumeLevel() {
    return volumeLevel;
  }

  public void setVolumeLevel(Integer volumeLevel) {
    this.volumeLevel = volumeLevel;
  }

  public PlayerStateInfo audioStreamIndex(Integer audioStreamIndex) {
    this.audioStreamIndex = audioStreamIndex;
    return this;
  }

   /**
   * The index of the now playing audio stream.
   * @return audioStreamIndex
  **/
  @Schema(description = "The index of the now playing audio stream.")
  public Integer getAudioStreamIndex() {
    return audioStreamIndex;
  }

  public void setAudioStreamIndex(Integer audioStreamIndex) {
    this.audioStreamIndex = audioStreamIndex;
  }

  public PlayerStateInfo subtitleStreamIndex(Integer subtitleStreamIndex) {
    this.subtitleStreamIndex = subtitleStreamIndex;
    return this;
  }

   /**
   * The index of the now playing subtitle stream.
   * @return subtitleStreamIndex
  **/
  @Schema(description = "The index of the now playing subtitle stream.")
  public Integer getSubtitleStreamIndex() {
    return subtitleStreamIndex;
  }

  public void setSubtitleStreamIndex(Integer subtitleStreamIndex) {
    this.subtitleStreamIndex = subtitleStreamIndex;
  }

  public PlayerStateInfo subtitleEnableReason(SubtitleEnableReason subtitleEnableReason) {
    this.subtitleEnableReason = subtitleEnableReason;
    return this;
  }

   /**
   * Get subtitleEnableReason
   * @return subtitleEnableReason
  **/
  @Schema(description = "")
  public SubtitleEnableReason getSubtitleEnableReason() {
    return subtitleEnableReason;
  }

  public void setSubtitleEnableReason(SubtitleEnableReason subtitleEnableReason) {
    this.subtitleEnableReason = subtitleEnableReason;
  }

  public PlayerStateInfo mediaSourceId(String mediaSourceId) {
    this.mediaSourceId = mediaSourceId;
    return this;
  }

   /**
   * The now playing media version identifier.
   * @return mediaSourceId
  **/
  @Schema(description = "The now playing media version identifier.")
  public String getMediaSourceId() {
    return mediaSourceId;
  }

  public void setMediaSourceId(String mediaSourceId) {
    this.mediaSourceId = mediaSourceId;
  }

  public PlayerStateInfo mediaSource(MediaSourceInfo mediaSource) {
    this.mediaSource = mediaSource;
    return this;
  }

   /**
   * Get mediaSource
   * @return mediaSource
  **/
  @Schema(description = "")
  public MediaSourceInfo getMediaSource() {
    return mediaSource;
  }

  public void setMediaSource(MediaSourceInfo mediaSource) {
    this.mediaSource = mediaSource;
  }

  public PlayerStateInfo playMethod(PlayMethod playMethod) {
    this.playMethod = playMethod;
    return this;
  }

   /**
   * Get playMethod
   * @return playMethod
  **/
  @Schema(description = "")
  public PlayMethod getPlayMethod() {
    return playMethod;
  }

  public void setPlayMethod(PlayMethod playMethod) {
    this.playMethod = playMethod;
  }

  public PlayerStateInfo repeatMode(RepeatMode repeatMode) {
    this.repeatMode = repeatMode;
    return this;
  }

   /**
   * Get repeatMode
   * @return repeatMode
  **/
  @Schema(description = "")
  public RepeatMode getRepeatMode() {
    return repeatMode;
  }

  public void setRepeatMode(RepeatMode repeatMode) {
    this.repeatMode = repeatMode;
  }

  public PlayerStateInfo sleepTimerMode(SleepTimerMode sleepTimerMode) {
    this.sleepTimerMode = sleepTimerMode;
    return this;
  }

   /**
   * Get sleepTimerMode
   * @return sleepTimerMode
  **/
  @Schema(description = "")
  public SleepTimerMode getSleepTimerMode() {
    return sleepTimerMode;
  }

  public void setSleepTimerMode(SleepTimerMode sleepTimerMode) {
    this.sleepTimerMode = sleepTimerMode;
  }

  public PlayerStateInfo sleepTimerEndTime(OffsetDateTime sleepTimerEndTime) {
    this.sleepTimerEndTime = sleepTimerEndTime;
    return this;
  }

   /**
   * Get sleepTimerEndTime
   * @return sleepTimerEndTime
  **/
  @Schema(description = "")
  public OffsetDateTime getSleepTimerEndTime() {
    return sleepTimerEndTime;
  }

  public void setSleepTimerEndTime(OffsetDateTime sleepTimerEndTime) {
    this.sleepTimerEndTime = sleepTimerEndTime;
  }

  public PlayerStateInfo subtitleOffset(Integer subtitleOffset) {
    this.subtitleOffset = subtitleOffset;
    return this;
  }

   /**
   * Get subtitleOffset
   * @return subtitleOffset
  **/
  @Schema(description = "")
  public Integer getSubtitleOffset() {
    return subtitleOffset;
  }

  public void setSubtitleOffset(Integer subtitleOffset) {
    this.subtitleOffset = subtitleOffset;
  }

  public PlayerStateInfo shuffle(Boolean shuffle) {
    this.shuffle = shuffle;
    return this;
  }

   /**
   * Get shuffle
   * @return shuffle
  **/
  @Schema(description = "")
  public Boolean isShuffle() {
    return shuffle;
  }

  public void setShuffle(Boolean shuffle) {
    this.shuffle = shuffle;
  }

  public PlayerStateInfo playbackRate(Double playbackRate) {
    this.playbackRate = playbackRate;
    return this;
  }

   /**
   * Get playbackRate
   * @return playbackRate
  **/
  @Schema(description = "")
  public Double getPlaybackRate() {
    return playbackRate;
  }

  public void setPlaybackRate(Double playbackRate) {
    this.playbackRate = playbackRate;
  }

  public PlayerStateInfo aspectRatio(String aspectRatio) {
    this.aspectRatio = aspectRatio;
    return this;
  }

   /**
   * Get aspectRatio
   * @return aspectRatio
  **/
  @Schema(description = "")
  public String getAspectRatio() {
    return aspectRatio;
  }

  public void setAspectRatio(String aspectRatio) {
    this.aspectRatio = aspectRatio;
  }

  public PlayerStateInfo customZoom(Double customZoom) {
    this.customZoom = customZoom;
    return this;
  }

   /**
   * Get customZoom
   * @return customZoom
  **/
  @Schema(description = "")
  public Double getCustomZoom() {
    return customZoom;
  }

  public void setCustomZoom(Double customZoom) {
    this.customZoom = customZoom;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlayerStateInfo playerStateInfo = (PlayerStateInfo) o;
    return Objects.equals(this.positionTicks, playerStateInfo.positionTicks) &&
        Objects.equals(this.canSeek, playerStateInfo.canSeek) &&
        Objects.equals(this.isPaused, playerStateInfo.isPaused) &&
        Objects.equals(this.isMuted, playerStateInfo.isMuted) &&
        Objects.equals(this.volumeLevel, playerStateInfo.volumeLevel) &&
        Objects.equals(this.audioStreamIndex, playerStateInfo.audioStreamIndex) &&
        Objects.equals(this.subtitleStreamIndex, playerStateInfo.subtitleStreamIndex) &&
        Objects.equals(this.subtitleEnableReason, playerStateInfo.subtitleEnableReason) &&
        Objects.equals(this.mediaSourceId, playerStateInfo.mediaSourceId) &&
        Objects.equals(this.mediaSource, playerStateInfo.mediaSource) &&
        Objects.equals(this.playMethod, playerStateInfo.playMethod) &&
        Objects.equals(this.repeatMode, playerStateInfo.repeatMode) &&
        Objects.equals(this.sleepTimerMode, playerStateInfo.sleepTimerMode) &&
        Objects.equals(this.sleepTimerEndTime, playerStateInfo.sleepTimerEndTime) &&
        Objects.equals(this.subtitleOffset, playerStateInfo.subtitleOffset) &&
        Objects.equals(this.shuffle, playerStateInfo.shuffle) &&
        Objects.equals(this.playbackRate, playerStateInfo.playbackRate) &&
        Objects.equals(this.aspectRatio, playerStateInfo.aspectRatio) &&
        Objects.equals(this.customZoom, playerStateInfo.customZoom);
  }

  @Override
  public int hashCode() {
    return Objects.hash(positionTicks, canSeek, isPaused, isMuted, volumeLevel, audioStreamIndex, subtitleStreamIndex, subtitleEnableReason, mediaSourceId, mediaSource, playMethod, repeatMode, sleepTimerMode, sleepTimerEndTime, subtitleOffset, shuffle, playbackRate, aspectRatio, customZoom);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlayerStateInfo {\n");
    
    sb.append("    positionTicks: ").append(toIndentedString(positionTicks)).append("\n");
    sb.append("    canSeek: ").append(toIndentedString(canSeek)).append("\n");
    sb.append("    isPaused: ").append(toIndentedString(isPaused)).append("\n");
    sb.append("    isMuted: ").append(toIndentedString(isMuted)).append("\n");
    sb.append("    volumeLevel: ").append(toIndentedString(volumeLevel)).append("\n");
    sb.append("    audioStreamIndex: ").append(toIndentedString(audioStreamIndex)).append("\n");
    sb.append("    subtitleStreamIndex: ").append(toIndentedString(subtitleStreamIndex)).append("\n");
    sb.append("    subtitleEnableReason: ").append(toIndentedString(subtitleEnableReason)).append("\n");
    sb.append("    mediaSourceId: ").append(toIndentedString(mediaSourceId)).append("\n");
    sb.append("    mediaSource: ").append(toIndentedString(mediaSource)).append("\n");
    sb.append("    playMethod: ").append(toIndentedString(playMethod)).append("\n");
    sb.append("    repeatMode: ").append(toIndentedString(repeatMode)).append("\n");
    sb.append("    sleepTimerMode: ").append(toIndentedString(sleepTimerMode)).append("\n");
    sb.append("    sleepTimerEndTime: ").append(toIndentedString(sleepTimerEndTime)).append("\n");
    sb.append("    subtitleOffset: ").append(toIndentedString(subtitleOffset)).append("\n");
    sb.append("    shuffle: ").append(toIndentedString(shuffle)).append("\n");
    sb.append("    playbackRate: ").append(toIndentedString(playbackRate)).append("\n");
    sb.append("    aspectRatio: ").append(toIndentedString(aspectRatio)).append("\n");
    sb.append("    customZoom: ").append(toIndentedString(customZoom)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

}
