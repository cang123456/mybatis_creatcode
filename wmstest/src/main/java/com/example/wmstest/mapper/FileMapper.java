package com.example.wmstest.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.wmstest.entity.File;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 文件存储表 Mapper 接口
 * </p>
 *
 * @author buyaola
 * @since 2026-03-13
 */
@Mapper
public interface FileMapper extends BaseMapper<File> {

}
