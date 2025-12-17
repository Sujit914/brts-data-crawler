package com.amdcity.common.utility;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class Utility {

	public static byte[] compressGZIP(String response) {
		if (response == null || response.length() == 0) {
			return null;
		}
		ByteArrayOutputStream byteStream = null;
		try {
			byteStream = new ByteArrayOutputStream();
			GZIPOutputStream gzipStream = new GZIPOutputStream(byteStream);
			gzipStream.write(response.getBytes(StandardCharsets.UTF_8));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return byteStream.toByteArray();
	}

	public static String decompress(byte[] compressed) throws IOException {
		if (compressed == null || compressed.length == 0) {
			return null ;
		}

		try (ByteArrayInputStream byteStream = new ByteArrayInputStream(compressed);
				GZIPInputStream gzipStream = new GZIPInputStream(byteStream);
				ByteArrayOutputStream outStream = new ByteArrayOutputStream()) {

			byte[] buffer = new byte[1024];
			int len;
			while ((len = gzipStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, len);
			}
			return outStream.toString(StandardCharsets.UTF_8.name());
		}
	}

}
