## Change log
----------------------

Version 2-SNAPSHOT
-------------

CHANGED:

- the view models and rest paths of the module `bundle-viewmodels` of bundle-management are classes of this application, in the packages `bundle.app.viewmodel` and `bundle.app.enumtype`; the module was never published, so the build needed a local copy of it (#19)
- names with characters outside ISO-8859-1 reach the server and come back as they were typed: the rest clients write and read JSON as UTF-8
- `GenericRestClient.findAll()` reads the answer once; it read it twice, and every call failed
