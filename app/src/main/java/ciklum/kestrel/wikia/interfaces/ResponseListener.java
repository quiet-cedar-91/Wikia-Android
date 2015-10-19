package ciklum.kestrel.wikia.interfaces;

import ciklum.kestrel.wikia.models.WikisResponse;

/**
 * Created by user on 10/14/15.
 */
public interface ResponseListener {

    public void onWikiResponse(WikisResponse wikisResponse);
}
