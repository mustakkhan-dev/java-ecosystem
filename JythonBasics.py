# Jython Basics (Python 2.7 syntax): using Java ArrayList & Collections
from java.util import ArrayList, Collections
from java.lang import System

langs = ArrayList()
for name in ["Scala", "Java", "Kotlin", "Groovy", "Jython"]:
    langs.add(name)

Collections.sort(langs)
print "Jython on Java %s" % System.getProperty("java.version")
print "Sorted Java ArrayList: %s" % langs
