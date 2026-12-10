// SPDX-FileCopyrightText: the original author or authors
// SPDX-License-Identifier: Apache-2.0

package org.papoose.config;

import java.io.IOException;
import java.util.logging.Logger;

import org.osgi.framework.InvalidSyntaxException;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;


/**
 * The Papoose implementation of the OSGi Configuration Admin service.
 */
public class ConfigurationAdminImpl implements ConfigurationAdmin
{
    private final static String CLASS_NAME = ConfigurationAdminImpl.class.getName();
    private final static Logger LOGGER = Logger.getLogger(CLASS_NAME);

    public Configuration createFactoryConfiguration(String factoryPid) throws IOException
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public Configuration createFactoryConfiguration(String factoryPid, String location) throws IOException
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public Configuration getConfiguration(String pid, String location) throws IOException
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public Configuration getConfiguration(String pid) throws IOException
    {
        return null;  //Todo change body of implemented methods use File | Settings | File Templates.
    }

    public Configuration[] listConfigurations(String filter) throws IOException, InvalidSyntaxException
    {
        return new Configuration[0];  //Todo change body of implemented methods use File | Settings | File Templates.
    }
}
