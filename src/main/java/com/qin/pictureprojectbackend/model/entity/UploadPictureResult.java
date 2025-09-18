package com.qin.pictureprojectbackend.model.entity;

import lombok.Data;
//用来接受图片解析信息，可以说是用来过渡的，最终入库的图片信息还是需要通过筛选来构造PictureVO
@Data
public class UploadPictureResult {  
  
    /**  
     * 图片地址  
     */  
    private String url;  
  
    /**  
     * 图片名称  
     */  
    private String picName;  
  
    /**  
     * 文件体积  
     */  
    private Long picSize;  
  
    /**  
     * 图片宽度  
     */  
    private int picWidth;  
  
    /**  
     * 图片高度  
     */  
    private int picHeight;  
  
    /**  
     * 图片宽高比  
     */  
    private Double picScale;  
  
    /**  
     * 图片格式  
     */  
    private String picFormat;

    /**
     * 缩略图地址
     */
    private String thumbnailUrl;
  
}
