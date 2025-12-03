// Alternative solution using selectList with limit
public void loadConfigFromDatabase() {
    try {
        List<Docx2MdConfigDO> configs = docx2MdConfigMapper.selectList(
            new LambdaQueryWrapper<Docx2MdConfigDO>()
                .orderByAsc(Docx2MdConfigDO::getId)
                .last("LIMIT 1")
        );
        Docx2MdConfigDO config = configs.isEmpty() ? null : configs.get(0);
        
        if (config != null) {
            this.enabled = config.getEnabled();
            this.serviceUrl = config.getServiceUrl();
            this.convertPath = config.getConvertPath();
            this.extractImages = config.getExtractImages();
            this.timeout = config.getTimeout();
            this.connectTimeout = config.getConnectTimeout();
            log.info("成功从数据库加载 Docx2Md 配置: serviceUrl={}", serviceUrl);
        } else {
            log.warn("数据库中未找到 Docx2Md 配置，使用默认配置");
        }
    } catch (Exception e) {
        log.error("从数据库加载 Docx2Md 配置失败，使用默认配置", e);
    }
}