// Another alternative using selectOne with proper query conditions
public void loadConfigFromDatabase() {
    try {
        Docx2MdConfigDO config = docx2MdConfigMapper.selectOne(
            new LambdaQueryWrapper<Docx2MdConfigDO>()
                .orderByAsc(Docx2MdConfigDO::getId)
        );
        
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