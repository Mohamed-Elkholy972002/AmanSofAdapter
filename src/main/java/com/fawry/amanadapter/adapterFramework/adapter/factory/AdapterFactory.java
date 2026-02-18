package com.fawry.amanadapter.adapterFramework.adapter.factory;

import com.fawry.amanadapter.adapterFramework.adapter.IAdapter;
import com.fawry.amanadapter.adapterFramework.adapter.Impl.Adapter;
import com.fawry.amanadapter.adapterFramework.connector.IAdapterConnector;
import com.fawry.amanadapter.adapterFramework.transformer.IAdapterTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component("adapterFactory")
@RequiredArgsConstructor
public class AdapterFactory {
    private final ApplicationContext applicationContext;

    public IAdapter createAdapter(String transformType, String connectorType) {
        IAdapterTransformer transformer = applicationContext.getBean(transformType, IAdapterTransformer.class);
        IAdapterConnector connector = applicationContext.getBean(connectorType,IAdapterConnector.class);
        return new Adapter(transformer, connector);
    }

}
