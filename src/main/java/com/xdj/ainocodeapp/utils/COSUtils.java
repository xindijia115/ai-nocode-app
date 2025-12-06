package com.xdj.ainocodeapp.utils;

import cn.hutool.core.io.FileTypeUtil;
import com.qcloud.cos.COSClient;
import com.qcloud.cos.exception.CosClientException;
import com.qcloud.cos.model.PutObjectRequest;
import com.xdj.ainocodeapp.config.COSProperties;
import com.xdj.ainocodeapp.exception.ApiException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * @author: DJ
 * @date: 2025-11-30  22:21
 * @description: 腾讯云COS工具类
 */
@Slf4j
@Component
public class COSUtils {
    @Resource
    private COSClient cosClient;

    private final COSProperties cosProperties;

    public static final String PHOTO_PREFIX = "img/";

    public COSUtils(COSProperties cosProperties) {
        this.cosProperties = cosProperties;
    }

    /**
     * 上传图片
     * jpg png gif
     *
     * @param file 要上传的图片
     * @return 图片子路径
     */
    public String uploadImg(MultipartFile file) {
        String fileName;
        try {
            fileName = file.getOriginalFilename();
            // 获取文件名后缀
            if (fileName == null) {
                throw new ApiException("文件名不能为空");
            }
            String substring = fileName.substring(fileName.lastIndexOf("."));
            File localFile = File.createTempFile(String.valueOf(System.currentTimeMillis()), substring);
            file.transferTo(localFile);
            String type = FileTypeUtil.getType(localFile);
            if (!type.equals("jpg") && !type.equals("png") && !type.equals("gif") && !type.equals("pdf") && !type.equals("xlsx") && !type.equals("docx")) {
                throw new ApiException("上传文件不是jpg, png, gif, pdf, xlsx, docx格式");
            }
            if (localFile.length() > 10485760) {
                throw new ApiException("上传的图片大于10MB，请减小大小后重试");
            }
            fileName = PHOTO_PREFIX + DigestUtils.md5DigestAsHex(String.valueOf(System.currentTimeMillis()).getBytes()) + substring;
            PutObjectRequest putObjectRequest = new PutObjectRequest(cosProperties.getBucketName(), fileName, localFile);
            cosClient.putObject(putObjectRequest);
        } catch (IOException e) {
            log.error(e.getMessage());
            throw new ApiException("文件存储出错，请重试");
        } catch (CosClientException e) {
            log.error("文件上传到COS失败[ErrMsg:{}]", e.getMessage());
            throw new ApiException("COS上传错误，请重试");
        }
        return fileName;
    }

    /**
     * 上传图片
     * jpg png gif
     *
     * @param file 要上传的图片
     * @return 完整访问路径
     */
    public String uploadImgWithUrl(MultipartFile file) {
        return cosProperties.getUrl() + uploadImg(file);
    }
}
