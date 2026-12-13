package cn.slibs.spring.http;

import lombok.Getter;
import lombok.ToString;

/**
 * 下载结果
 *
 * @since 0.3.1
 */
@Getter
@ToString(exclude = {"bytes"})
public class DownloadResult {
    private final String filename;
    private final String sourceFilename;
    private final byte[] bytes;
    private final String path;

    private DownloadResult(String filename, String sourceFilename, byte[] bytes, String path) {
        this.filename = filename;
        this.sourceFilename = sourceFilename;
        this.bytes = bytes;
        this.path = path;
    }

    public static DownloadResult ofBytes(String filename, String sourceFilename, byte[] bytes) {
        return new DownloadResult(filename, sourceFilename, bytes, null);
    }

    public static DownloadResult ofFile(String filename, String sourceFilename, String path) {
        return new DownloadResult(filename, sourceFilename, null, path);
    }
}
