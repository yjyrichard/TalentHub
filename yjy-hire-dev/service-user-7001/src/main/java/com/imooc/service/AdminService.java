package com.imooc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.imooc.pojo.Admin;
import com.imooc.pojo.bo.AdminBO;
import com.imooc.pojo.bo.CreateAdminBO;
import com.imooc.pojo.bo.UpdateAdminBO;
import com.imooc.utils.PagedGridResult;

/**
 * <p>
 * 慕聘网运营管理系统的admin账户表，仅登录，不提供注册 服务类
 * </p>
 *
 */
public interface AdminService {

    /**
     * 创建Admin账号
     * @param createAdminBO
     */
    public void createAdmin(CreateAdminBO createAdminBO);
    /**
     * 查询admin列表
     * @param accountName
     * @param page
     * @param limit
     * @return
     */
    public PagedGridResult getAdminList(String accountName,
                                        Integer page,
                                        Integer limit);

    /**
     * 删除admin账号
     * @param username
     */
    public void deleteAdmin(String username);

    /**
     * 查询admin信息
     * @param adminId
     * @return
     */
    public Admin getById(String adminId);

    /**
     * 更新admin信息
     * @param adminBO
     */
    public void updateAdmin(UpdateAdminBO adminBO);
}
