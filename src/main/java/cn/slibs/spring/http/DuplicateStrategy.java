package cn.slibs.spring.http;

/**
 * 下载文件重名策略
 *
 * @since 0.3.1
 */
public enum DuplicateStrategy {
    FAIL,
    OVERWRITE,
    RENAME,
    SKIP
}
