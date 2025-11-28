package com.xmlvhy.shop.service.impl;

import com.xmlvhy.shop.dao.PointsRedeemDao;
import com.xmlvhy.shop.pojo.PointsRedeem;
import com.xmlvhy.shop.service.PointsRedeemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分兑换业务类实现
 */
@Service
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class PointsRedeemServiceImpl implements PointsRedeemService {

    @Autowired
    private PointsRedeemDao pointsRedeemDao;

    @Override
    public Boolean savePointsRedeem(PointsRedeem pointsRedeem) {
        int rows = pointsRedeemDao.insertPointsRedeem(pointsRedeem);
        return rows > 0;
    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PointsRedeem> getPointsRedeemsByCustomerId(Integer customerId) {
        return pointsRedeemDao.selectPointsRedeemsByCustomerId(customerId);
    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PointsRedeem getPointsRedeemById(Integer redeemId) {
        return pointsRedeemDao.selectPointsRedeemById(redeemId);
    }

    @Override
    public Boolean updatePointsRedeemStatus(Integer redeemId, Integer status) {
        int rows = pointsRedeemDao.updatePointsRedeemStatus(redeemId, status);
        return rows > 0;
    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PointsRedeem> getPointsRedeemsByStatus(Integer status) {
        return pointsRedeemDao.selectPointsRedeemsByStatus(status);
    }
}