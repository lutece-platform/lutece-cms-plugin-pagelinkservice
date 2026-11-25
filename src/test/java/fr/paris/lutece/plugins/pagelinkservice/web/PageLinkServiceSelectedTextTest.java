/*
 * Copyright (c) 2002-2025, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.pagelinkservice.web;

import org.junit.jupiter.api.Test;

import fr.paris.lutece.portal.business.user.AdminUser;
import fr.paris.lutece.portal.business.user.AdminUserHome;
import fr.paris.lutece.test.AdminUserUtils;
import fr.paris.lutece.test.LuteceTestCase;
import fr.paris.lutece.test.mocks.MockHttpServletRequest;

/**
 * The text selected in the editor stays the name of the link after a search of the pages
 */
public class PageLinkServiceSelectedTextTest extends LuteceTestCase
{
    private static final String SELECTED_TEXT = "cliquez \"ici\"";

    /**
     * The selector shows the selected text in the name of the link, and its search form sends it again
     */
    @Test
    public void testSelectedTextIsKeptBySearch( )
    {
        MockHttpServletRequest request = new MockHttpServletRequest( );
        AdminUser user = AdminUserHome.findByPrimaryKey( 1 );
        user.setRoles( AdminUserHome.getRolesListForUser( user.getUserId( ) ) );
        AdminUserUtils.registerAdminUser( request, user );
        request.addParameter( "plugin_name", "pagelinkservice" );
        request.addParameter( "input", "content" );
        request.addParameter( "page_name", "" );
        request.addParameter( "selected_text", SELECTED_TEXT );

        String strHtml = new PageLinkServiceJspBean( ).getInsertServiceSelectorUI( request );

        assertTrue( strHtml.matches( "(?s).*<form[^>]*name=\"fsearch\".*name=\"selected_text\"[^>]*value=\"cliquez &quot;ici&quot;\".*</form>.*<form[^>]*name=\"fenvoi\".*" ), strHtml );
        assertTrue( strHtml.matches( "(?s).*name=\"name\"[^>]*value=\"cliquez &quot;ici&quot;\".*" )
                || strHtml.matches( "(?s).*value=\"cliquez &quot;ici&quot;\"[^>]*name=\"name\".*" ), strHtml );
    }
}
