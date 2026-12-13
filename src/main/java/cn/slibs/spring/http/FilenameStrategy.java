package cn.slibs.spring.http;

/**
 * 下载文件名策略
 *
 * @since 0.3.1
 */
public enum FilenameStrategy {
    ORIGINAL,
    ORIGINAL_REQUIRED,
    CUSTOM,
    UUID
}
