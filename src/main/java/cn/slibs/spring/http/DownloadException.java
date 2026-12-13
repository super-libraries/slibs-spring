package cn.slibs.spring.http;

/**
 * 下载异常
 *
 * @since 0.3.1
 */
public class DownloadException extends RuntimeException {
    public DownloadException(String message) {
        super(message);
    }
}
