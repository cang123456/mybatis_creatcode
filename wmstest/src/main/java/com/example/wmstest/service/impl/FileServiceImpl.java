package com.example.wmstest.service.impl;

import com.example.wmstest.entity.File;
import com.example.wmstest.mapper.FileMapper;
import com.example.wmstest.service.IFileService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 文件存储表 服务实现类
 * </p>
 *
 * @author buyaola
 * @since 2026-03-13
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, File> implements IFileService {

}
