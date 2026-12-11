// SPDX-FileCopyrightText: the original author or authors
// SPDX-License-Identifier: Apache-2.0

package org.papoose.config;

import org.osgi.framework.InvalidSyntaxException;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;

import java.io.IOException;
import java.util.logging.Logger;

/** The Papoose implementation of the OSGi Configuration Admin service. */
public class ConfigurationAdminImpl implements ConfigurationAdmin {
    private static final String CLASS_NAME = ConfigurationAdminImpl.class.getName();
    private static final Logger LOGGER = Logger.getLogger(CLASS_NAME);

    @Override
    public Configuration createFactoryConfiguration(String factoryPid) throws IOException {
        return null; // TODO: Implement this method.
    }

    @Override
    public Configuration createFactoryConfiguration(String factoryPid, String location)
            throws IOException {
        return null; // TODO: Implement this method.
    }

    @Override
    public Configuration getConfiguration(String pid, String location) throws IOException {
        return null; // TODO: Implement this method.
    }

    @Override
    public Configuration getConfiguration(String pid) throws IOException {
        return null; // TODO: Implement this method.
    }

    @Override
    public Configuration[] listConfigurations(String filter)
            throws IOException, InvalidSyntaxException {
        return new Configuration[0]; // TODO: Implement this method.
    }
}
