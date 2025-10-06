module dev.ultreon.corelibs.registries {
    exports dev.ultreon.libs.registries.v0;
    exports dev.ultreon.libs.registries.v0.exception;
    exports dev.ultreon.libs.registries.v0.event;
    requires org.jetbrains.annotations;
    requires dev.ultreon.corelibs.events;
    requires dev.ultreon.corelibs.collections;
    requires dev.ultreon.corelibs.commons;
}