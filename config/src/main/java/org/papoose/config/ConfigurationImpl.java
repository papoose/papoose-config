// SPDX-FileCopyrightText: the original author or authors
// SPDX-License-Identifier: Apache-2.0

package org.papoose.config;

import java.io.IOException;
import java.util.Dictionary;
import java.util.logging.Logger;

import org.osgi.service.cm.Configuration;


/**
 * The Papoose implementation of an OSGi Configuration Admin {@link Configuration} object.
 */
public class ConfigurationImpl implements Configuration
{
    private final static String CLASS_NAME = ConfigurationImpl.class.getName();
    private final static Logger LOGGER = Logger.getLogger(CLASS_NAME);

    public String getPid()
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    @SuppressWarnings("rawtypes")
    public Dictionary getProperties()
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    @SuppressWarnings("rawtypes")
    public void update(Dictionary properties) throws IOException
    {
        //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public void delete() throws IOException
    {
        //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public String getFactoryPid()
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public void update() throws IOException
    {
        //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public void setBundleLocation(String bundleLocation)
    {
        //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public String getBundleLocation()
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }
}
