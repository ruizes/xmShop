package com.xmlvhy.shop.service.impl;

import com.xmlvhy.shop.dao.PointsLogDao;
import com.xmlvhy.shop.pojo.PointsLog;
import com.xmlvhy.shop.service.PointsLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Author: AI Assistant
 * Date: 2025-05-30
 * Description: 积分日志业务类实现
 */
@Service
@Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class PointsLogServiceImpl implements PointsLogService {

    @Autowired
    private PointsLogDao pointsLogDao;

    @Override
    public Boolean savePointsLog(PointsLog pointsLog) {
        int rows = pointsLogDao.insertPointsLog(pointsLog);
        return rows > 0;
    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PointsLog> getPointsLogsByCustomerId(Integer customerId) {
        return pointsLogDao.selectPointsLogsByCustomerId(customerId);
    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PointsLog> getPointsLogsByCustomerIdAndDateRange(Integer customerId, Date startDate, Date endDate) {
        return pointsLogDao.selectPointsLogsByCustomerIdAndDateRange(customerId, startDate, endDate);
    }

    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Integer getExpiringPoints(Integer customerId, Integer daysBeforeExpire) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, daysBeforeExpire);
        Date futureDate = calendar.getTime();
        return pointsLogDao.selectExpiringPoints(customerId, futureDate);
    }

    @Override
    public Integer expirePoints(Integer customerId) {
        return pointsLogDao.expirePoints(customerId, new Date());
    }
}