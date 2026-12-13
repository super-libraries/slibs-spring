package cn.slibs.spring.http;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import org.springframework.http.HttpMethod;

/**
 * 下载配置
 *
 * @since 0.3.1
 */
@Getter
@Builder
@ToString
public class DownloadOptions {
    private String name;

    @Builder.Default
    private FilenameStrategy strategy = FilenameStrategy.ORIGINAL;

    @Builder.Default
    private boolean keepExtension = true;

    @Builder.Default
    private DuplicateStrategy duplicateStrategy = DuplicateStrategy.OVERWRITE;

    @Builder.Default
    private HttpMethod httpMethod = HttpMethod.GET;

    private static final DownloadOptions DEFAULT = DownloadOptions.builder().build();

    public static DownloadOptions defaults() {
        return DEFAULT;
    }

    public static DownloadOptions ofName(String name) {
        return builder().name(name).build();
    }

    public static DownloadOptions ofCustomName(String name) {
        return builder().strategy(FilenameStrategy.CUSTOM).name(name).build();
    }
}
