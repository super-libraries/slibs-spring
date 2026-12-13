package cn.slibs.spring.http;

import com.iofairy.falcon.zip.ArchiveFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.net.URI;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

final class DownloadSupport {
    private DownloadSupport() {
    }

    static Path destination(Path dir, String name, DuplicateStrategy strategy) throws IOException {
        Path target = dir.resolve(name);
        switch (strategy) {
            case FAIL:
                Files.createFile(target);
                return target;
            case RENAME:
                int dot = name.lastIndexOf('.');
                String base = dot > 0 ? name.substring(0, dot) : name;
                String ext = dot > 0 ? name.substring(dot) : "";
                for (int i = 1; ; i++) {
                    Path candidate = dir.resolve(base + "_" + i + ext);
                    try {
                        Files.createFile(candidate);
                        return candidate;
                    } catch (FileAlreadyExistsException ignored) {
                        // 尝试下一个序号
                    }
                }
            case SKIP:
                if (Files.exists(target)) return null;
                Files.createFile(target);
                return target;
            case OVERWRITE:
            default:
                Files.deleteIfExists(target);
                return target;
        }
    }

    static String sourceFilename(HttpHeaders headers, URI uri) {
        String name = null;
        try {
            name = trimToNull(headers.getContentDisposition().getFilename());
        } catch (IllegalArgumentException ignored) {
            // 响应头格式无效时使用 URL 路径
        }
        if (name == null && uri.getPath() != null) {
            name = trimToNull(basename(uri.getPath()));
        }
        return name;
    }

    static String resolveFilename(String source, DownloadOptions options) {
        String chosen;
        switch (options.getStrategy()) {
            case CUSTOM:
                if (!StringUtils.hasText(options.getName())) {
                    throw new DownloadException("CUSTOM 策略需要指定文件名");
                }
                chosen = options.getName();
                break;
            case UUID:
                chosen = newUuid();
                break;
            case ORIGINAL_REQUIRED:
                if (source != null) {
                    chosen = source;
                } else if (StringUtils.hasText(options.getName())) {
                    chosen = options.getName();
                } else {
                    throw new DownloadException("无法获取原始文件名");
                }
                break;
            case ORIGINAL:
            default:
                if (source != null) {
                    chosen = source;
                } else if (StringUtils.hasText(options.getName())) {
                    chosen = options.getName();
                } else {
                    chosen = newUuid();
                }
                break;
        }
        if (options.isKeepExtension() && extension(chosen).isEmpty()) {
            String ext = extension(source);
            if (!ext.isEmpty()) {
                chosen = chosen + ext;
            }
        }
        return safeFileName(chosen);
    }

    private static String newUuid() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    private static String extension(String name) {
        if (name == null) return "";
        String base = basename(name);
        int lastDot = base.lastIndexOf('.');
        if (lastDot <= 0 || lastDot == base.length() - 1) return "";
        int prevDot = base.lastIndexOf('.', lastDot - 1);
        if (prevDot >= 0 && prevDot < lastDot - 1) {
            String two = base.substring(prevDot + 1);
            ArchiveFormat format = ArchiveFormat.of(two);
            if (format != null && format.isMultiExtsFormat()) {
                return "." + two;
            }
        }
        String one = base.substring(lastDot + 1);
        if (one.length() > 16 || !one.matches("[A-Za-z0-9]+")) return "";
        return "." + one;
    }

    private static String basename(String path) {
        return path.substring(Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\')) + 1);
    }

    private static String safeFileName(String name) {
        if (name == null) return null;
        String safe = basename(name).trim()
                .replaceAll("[\\p{Cntrl}<>:\"|?*]", "_")
                .replaceAll("[ .]+$", "");
        if (safe.length() > 200) {
            safe = safe.substring(0, 200);
        }
        if (safe.isEmpty()) return null;
        return safe.matches("(?i)(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(\\..*)?") ? "_" + safe : safe;
    }

    private static String trimToNull(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        return value.trim();
    }
}
