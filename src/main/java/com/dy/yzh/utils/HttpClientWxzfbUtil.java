package com.dy.yzh.utils;


import com.alibaba.fastjson.JSONObject;
import org.apache.commons.lang.StringUtils;
import org.apache.http.Header;
import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URLEncoder;
import java.util.*;


public class HttpClientWxzfbUtil {

    private static String cookie = "enter_pc_once=1; UIFID_TEMP=1095a6dff7695ad7d7bcf6d11c9f5d2a106aea3524d1e5d99f3ea5d6bdd89617c861a1aa03c180952ac4e5bef9595dd232ba008055def4fca59c72abe69d18913ff2dc3927616320531db1c2e338d0626e8446a032c7f8abfc72ce24929f57daae2416ee8248c6c3d0c4f3fcf078c53f; hevc_supported=true; bd_ticket_guard_client_web_domain=2; SEARCH_UN_LOGIN_PV_CURR_DAY=%7B%22date%22%3A1777646100910%2C%22count%22%3A2%7D; passport_assist_user=CkGCU_VbvOc7IuGOEoLcTU_eMoWgdNP7aZaKOrcBe9SgHoxooWa0dD3XtGLTwbgKfkZMw2iE06ur6inSwHrK5Z6W4RpKCjwAAAAAAAAAAAAAUF6taAy31QjkrZz1n0ucQOxEWeAy2rDn5xmXSHGAb2QGc6i8-YlmxUvQpYFBwAzWCWoQl6eQDhiJr9ZUIAEiAQMaO7iE; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; uid_tt=a5ba895ae63c660003ab877ca3adbfc2; uid_tt_ss=a5ba895ae63c660003ab877ca3adbfc2; sid_tt=c2d7caf2a50b672552f68c46f1ab4274; sessionid=c2d7caf2a50b672552f68c46f1ab4274; sessionid_ss=c2d7caf2a50b672552f68c46f1ab4274; is_staff_user=false; has_biz_token=false; _bd_ticket_crypt_cookie=509139c2e70fc5127e03ec6c59dd249d; __security_mc_1_s_sdk_sign_data_key_web_protect=90625c83-4d10-aec1; __security_mc_1_s_sdk_cert_key=e7acd27b-489b-93aa; __security_mc_1_s_sdk_crypt_sdk=9a23399c-4670-8ef4; __security_server_data_status=1; login_time=1777646116821; SEARCH_RESULT_LIST_TYPE=%22single%22; passport_csrf_token=5d961138685766f9e6c143894c2cd4bd; passport_csrf_token_default=5d961138685766f9e6c143894c2cd4bd; is_dash_user=1; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; my_rd=2; SelfTabRedDotControl=%5B%7B%22id%22%3A%227630781479996983348%22%2C%22u%22%3A13%2C%22c%22%3A0%7D%2C%7B%22id%22%3A%227486823069055453210%22%2C%22u%22%3A35%2C%22c%22%3A35%7D%5D; publish_badge_show_info=%221%2C0%2C0%2C1779806085893%22; sid_guard=c2d7caf2a50b672552f68c46f1ab4274%7C1779806092%7C5184000%7CSat%2C+25-Jul-2026+14%3A34%3A52+GMT; session_tlb_tag=sttt%7C4%7CwtfK8qULZyVS9oxG8atCdP_________qJCgLP37Qtn8-2x2Fn4-r44MlEacjQ_WSVorbx0X3Ma0%3D; sid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; ssid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; PhoneResumeUidCacheV1=%7B%221322036781136620%22%3A%7B%22time%22%3A1779985580224%2C%22noClick%22%3A1%7D%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EzMzYlMkMlMjJjbGllbnRIZWlnaHQlMjIlM0ExMjI1JTJDJTIyd2lkdGglMjIlM0EzMzYlMkMlMjJoZWlnaHQlMjIlM0ExMjI1JTJDJTIyZGV2aWNlUGl4ZWxSYXRpbyUyMiUzQTElMkMlMjJ1c2VyQWdlbnQlMjIlM0ElMjJNb3ppbGxhJTJGNS4wJTIwKFdpbmRvd3MlMjBOVCUyMDEwLjAlM0IlMjBXaW42NCUzQiUyMHg2NCklMjBBcHBsZVdlYktpdCUyRjUzNy4zNiUyMChLSFRNTCUyQyUyMGxpa2UlMjBHZWNrbyklMjBDaHJvbWUlMkYxNDguMC4wLjAlMjBTYWZhcmklMkY1MzcuMzYlMjIlN0Q=; playRecommendGuideTagCount=14; totalRecommendGuideTagCount=14; vdg_s=1; strategyABtestKey=%221780157027.865%22; ttwid=1%7CBVENgFlNYMIYjDpoGEY0vnWr0ygD3C5l6jhdeLVN6PM%7C1780157027%7Ca08df086cbc8b7c0406f1c7adb6a0ec6ec50b908607c993a0a6cf352322a7914; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; is_support_rtm_web_ts=1; IsDouyinActive=true; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1920%2C%5C%22screen_height%5C%22%3A1080%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A20%2C%5C%22device_memory%5C%22%3A32%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A250%7D%22; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F0%2F1780213862158%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F1780213262159%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTThPK3grYUZVK0ZacGxYanBXdkVnVXlxUEhYQUNpZzg1bmdWeUlMQVhjdEVCYTRYb3FjblA4aGs5RmZnL280RGVOVkp1Z3FLNXVlYXFjNHdRNDR6cHM9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; odin_tt=ab08932313581785a7507e8b6c8d282b6aac6f669823fa1a3d71c250636d72080b64fe30a8853e9a007d535499cbaf74830bb7d2a2e2168545c9bfd661b955b1; biz_trace_id=e4fd1ded; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e582729277672715a646971273f2763646976602729277f6b5a666475273f2763646976602729276d6a6e5a6b6a716c273f2763646976602729276c6b6f5a7f6367273f27636469766027292771273f27353535353237363437353d3234272927676c715a75776a716a666a69273f2763646976602778; bit_env=SXlVGWoGE3Xyovq4BihJIuB_xp2dLeCrBEUdA4LuGMCRFSqB-09pOqNZl74JkAF98Hcsxwcx4dp9d8bnrNM8KhaL9x8xnTP7CuTQnpldf9SRhWRa6lKnamMHPAwFuZq3voj9eS63iuqihhUTN1H8Zkzuli6eDpqhhh0D-p7qoUUz22Y-cME06-FQKC7sP1clj1AR0HrOtLU5iikyl8D512k0Ez4qxS7Uzj_NSntXOUHbXTp015fn9l23D3yIHg32bOaKTF0ZsaCNL7ct0zaAN2KYBSWrDC7jOYaftrHI9alpz8x2flGiC6aXl4PhOe0RcqoX7kT877VMg91DrMfFSW7JClUy7Qo1TqQpETwK0kFUL5RmT8mV_lbDiMSl-y1gsq2Z9OdD2w3VbHzmCONU5gTyApvesHlBKNqTV5iKJck3ehZqhbL352uXg1AQCjE0c9U5u-zE0-OalE1Wj5RMsZaqeziTtDuxH2VjiulenrZ44NA_d0o9rU-CZEgW4cjr; gulu_source_res=eyJwX2luIjoiYzI2YmJhYzE0ZTUwZDg3M2I0OGE2ZmEwMGJiODE4NzA5MzQ3N2ZhODY1MmFkYmNjODJkZDcyOWQxOTJhZjhlNCJ9; passport_auth_mix_state=fbqgzb51hz99fc82xlz8u05bk9wyvvmskzy2jbo00sfds9ya; bd_ticket_guard_client_data_v2=eyJyZWVfcHVibGljX2tleSI6IkJNOE8reCthRlUrRlpwbFhqcFd2RWdVeXFQSFhBQ2lnODVuZ1Z5SUxBWGN0RUJhNFhvcWNuUDhoazlGZmcvbzREZU5WSnVncUs1dWVhcWM0d1E0NHpwcz0iLCJ0c19zaWduIjoidHMuMi45ZGM3NGU2MmIxMGRhZTZlMzM5YmE0OTdkZDVmZWZjMDhiNTQ0OWU2NmRmNDM3YWVkNTgyNTI0OWQ1NTc3ZWVmYzRmYmU4N2QyMzE5Y2YwNTMxODYyNGNlZGExNDkxMWNhNDA2ZGVkYmViZWRkYjJlMzBmY2U4ZDRmYTAyNTc1ZCIsInJlcV9jb250ZW50Ijoic2VjX3RzIiwicmVxX3NpZ24iOiJRWHYyQWZDdkhoSGxFSUlXekY3ckhEUERHaU1KbE9zbzJiaFYxc0FaeXlFPSIsInNlY190cyI6IiNmbExuTU5hRE5vY3A2Qk5mV1BOTGhJeGRPYnp0Z2tqeFlVWVBzR0NkMSt1V2lFL3lIMFZRYXYrL244VkUifQ%3D%3D";
    private static String cookie1 = "enter_pc_once=1; UIFID_TEMP=1095a6dff7695ad7d7bcf6d11c9f5d2a106aea3524d1e5d99f3ea5d6bdd89617c861a1aa03c180952ac4e5bef9595dd232ba008055def4fca59c72abe69d18913ff2dc3927616320531db1c2e338d0626e8446a032c7f8abfc72ce24929f57daae2416ee8248c6c3d0c4f3fcf078c53f; hevc_supported=true; bd_ticket_guard_client_web_domain=2; SEARCH_UN_LOGIN_PV_CURR_DAY=%7B%22date%22%3A1777646100910%2C%22count%22%3A2%7D; passport_assist_user=CkGCU_VbvOc7IuGOEoLcTU_eMoWgdNP7aZaKOrcBe9SgHoxooWa0dD3XtGLTwbgKfkZMw2iE06ur6inSwHrK5Z6W4RpKCjwAAAAAAAAAAAAAUF6taAy31QjkrZz1n0ucQOxEWeAy2rDn5xmXSHGAb2QGc6i8-YlmxUvQpYFBwAzWCWoQl6eQDhiJr9ZUIAEiAQMaO7iE; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; uid_tt=a5ba895ae63c660003ab877ca3adbfc2; uid_tt_ss=a5ba895ae63c660003ab877ca3adbfc2; sid_tt=c2d7caf2a50b672552f68c46f1ab4274; sessionid=c2d7caf2a50b672552f68c46f1ab4274; sessionid_ss=c2d7caf2a50b672552f68c46f1ab4274; is_staff_user=false; has_biz_token=false; _bd_ticket_crypt_cookie=509139c2e70fc5127e03ec6c59dd249d; __security_mc_1_s_sdk_sign_data_key_web_protect=90625c83-4d10-aec1; __security_mc_1_s_sdk_cert_key=e7acd27b-489b-93aa; __security_mc_1_s_sdk_crypt_sdk=9a23399c-4670-8ef4; __security_server_data_status=1; login_time=1777646116821; SEARCH_RESULT_LIST_TYPE=%22single%22; passport_csrf_token=5d961138685766f9e6c143894c2cd4bd; passport_csrf_token_default=5d961138685766f9e6c143894c2cd4bd; is_dash_user=1; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; my_rd=2; SelfTabRedDotControl=%5B%7B%22id%22%3A%227630781479996983348%22%2C%22u%22%3A13%2C%22c%22%3A0%7D%2C%7B%22id%22%3A%227486823069055453210%22%2C%22u%22%3A35%2C%22c%22%3A35%7D%5D; publish_badge_show_info=%221%2C0%2C0%2C1779806085893%22; sid_guard=c2d7caf2a50b672552f68c46f1ab4274%7C1779806092%7C5184000%7CSat%2C+25-Jul-2026+14%3A34%3A52+GMT; session_tlb_tag=sttt%7C4%7CwtfK8qULZyVS9oxG8atCdP_________qJCgLP37Qtn8-2x2Fn4-r44MlEacjQ_WSVorbx0X3Ma0%3D; sid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; ssid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; PhoneResumeUidCacheV1=%7B%221322036781136620%22%3A%7B%22time%22%3A1779985580224%2C%22noClick%22%3A1%7D%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EzMzYlMkMlMjJjbGllbnRIZWlnaHQlMjIlM0ExMjI1JTJDJTIyd2lkdGglMjIlM0EzMzYlMkMlMjJoZWlnaHQlMjIlM0ExMjI1JTJDJTIyZGV2aWNlUGl4ZWxSYXRpbyUyMiUzQTElMkMlMjJ1c2VyQWdlbnQlMjIlM0ElMjJNb3ppbGxhJTJGNS4wJTIwKFdpbmRvd3MlMjBOVCUyMDEwLjAlM0IlMjBXaW42NCUzQiUyMHg2NCklMjBBcHBsZVdlYktpdCUyRjUzNy4zNiUyMChLSFRNTCUyQyUyMGxpa2UlMjBHZWNrbyklMjBDaHJvbWUlMkYxNDguMC4wLjAlMjBTYWZhcmklMkY1MzcuMzYlMjIlN0Q=; playRecommendGuideTagCount=14; totalRecommendGuideTagCount=14; vdg_s=1; strategyABtestKey=%221780157027.865%22; ttwid=1%7CBVENgFlNYMIYjDpoGEY0vnWr0ygD3C5l6jhdeLVN6PM%7C1780157027%7Ca08df086cbc8b7c0406f1c7adb6a0ec6ec50b908607c993a0a6cf352322a7914; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; is_support_rtm_web_ts=1; IsDouyinActive=true; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1920%2C%5C%22screen_height%5C%22%3A1080%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A20%2C%5C%22device_memory%5C%22%3A32%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A250%7D%22; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F0%2F1780213862158%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F1780213262159%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTThPK3grYUZVK0ZacGxYanBXdkVnVXlxUEhYQUNpZzg1bmdWeUlMQVhjdEVCYTRYb3FjblA4aGs5RmZnL280RGVOVkp1Z3FLNXVlYXFjNHdRNDR6cHM9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; odin_tt=ab08932313581785a7507e8b6c8d282b6aac6f669823fa1a3d71c250636d72080b64fe30a8853e9a007d535499cbaf74830bb7d2a2e2168545c9bfd661b955b1; biz_trace_id=e4fd1ded; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e582729277672715a646971273f2763646976602729277f6b5a666475273f2763646976602729276d6a6e5a6b6a716c273f2763646976602729276c6b6f5a7f6367273f27636469766027292771273f27353535353237363437353d3234272927676c715a75776a716a666a69273f2763646976602778; bit_env=SXlVGWoGE3Xyovq4BihJIuB_xp2dLeCrBEUdA4LuGMCRFSqB-09pOqNZl74JkAF98Hcsxwcx4dp9d8bnrNM8KhaL9x8xnTP7CuTQnpldf9SRhWRa6lKnamMHPAwFuZq3voj9eS63iuqihhUTN1H8Zkzuli6eDpqhhh0D-p7qoUUz22Y-cME06-FQKC7sP1clj1AR0HrOtLU5iikyl8D512k0Ez4qxS7Uzj_NSntXOUHbXTp015fn9l23D3yIHg32bOaKTF0ZsaCNL7ct0zaAN2KYBSWrDC7jOYaftrHI9alpz8x2flGiC6aXl4PhOe0RcqoX7kT877VMg91DrMfFSW7JClUy7Qo1TqQpETwK0kFUL5RmT8mV_lbDiMSl-y1gsq2Z9OdD2w3VbHzmCONU5gTyApvesHlBKNqTV5iKJck3ehZqhbL352uXg1AQCjE0c9U5u-zE0-OalE1Wj5RMsZaqeziTtDuxH2VjiulenrZ44NA_d0o9rU-CZEgW4cjr; gulu_source_res=eyJwX2luIjoiYzI2YmJhYzE0ZTUwZDg3M2I0OGE2ZmEwMGJiODE4NzA5MzQ3N2ZhODY1MmFkYmNjODJkZDcyOWQxOTJhZjhlNCJ9; passport_auth_mix_state=fbqgzb51hz99fc82xlz8u05bk9wyvvmskzy2jbo00sfds9ya; bd_ticket_guard_client_data_v2=eyJyZWVfcHVibGljX2tleSI6IkJNOE8reCthRlUrRlpwbFhqcFd2RWdVeXFQSFhBQ2lnODVuZ1Z5SUxBWGN0RUJhNFhvcWNuUDhoazlGZmcvbzREZU5WSnVncUs1dWVhcWM0d1E0NHpwcz0iLCJ0c19zaWduIjoidHMuMi45ZGM3NGU2MmIxMGRhZTZlMzM5YmE0OTdkZDVmZWZjMDhiNTQ0OWU2NmRmNDM3YWVkNTgyNTI0OWQ1NTc3ZWVmYzRmYmU4N2QyMzE5Y2YwNTMxODYyNGNlZGExNDkxMWNhNDA2ZGVkYmViZWRkYjJlMzBmY2U4ZDRmYTAyNTc1ZCIsInJlcV9jb250ZW50Ijoic2VjX3RzIiwicmVxX3NpZ24iOiJRWHYyQWZDdkhoSGxFSUlXekY3ckhEUERHaU1KbE9zbzJiaFYxc0FaeXlFPSIsInNlY190cyI6IiNmbExuTU5hRE5vY3A2Qk5mV1BOTGhJeGRPYnp0Z2tqeFlVWVBzR0NkMSt1V2lFL3lIMFZRYXYrL244VkUifQ%3D%3D";
//    private static String cookie2 = "ttwid=1%7CJDb7IvamnN7rHCt_1VUfum2rtLKZCldBbWjMyFnop1E%7C1706416334%7Ce9fbf367cb6a2663b0d2558f1393d6e23e46a93668f7bedbf2c5b68579474ec4; passport_csrf_token=0a2a2f64aad5c4a7673a68081639db5f; passport_csrf_token_default=0a2a2f64aad5c4a7673a68081639db5f; bd_ticket_guard_client_web_domain=2; passport_assist_user=ClBMtsyFzQNR-amjZZ9U9tTi5XfummxzvhL2IjltZ1lvvgsOKcWZNJEvAQlU8qENuzF5HKj7H_atgTPpbCjKK-wLOVTIBVjosMQADIPa-gPolRpKCjzJgS_xpbQbarQKFIPkReIeqpvxP67Wrogh8aRwZE2tUqwK99tPrbllUO_j8aQlKat2AM_5wvkywXpgWAIQh-3HDRiJr9ZUIAEiAQO91PSk; n_mh=9-mIeuD4wZnlYrrOvfzG3MuT6aQmCUtmr8FxV8Kl8xY; sso_uid_tt=dbe0d9d60d866d72bb067aa8d3ceeb0b; sso_uid_tt_ss=dbe0d9d60d866d72bb067aa8d3ceeb0b; toutiao_sso_user=476b977eaa608c705a5426f188a05fb6; toutiao_sso_user_ss=476b977eaa608c705a5426f188a05fb6; sid_ucp_sso_v1=1.0.0-KDE4ZGFmZTM3NzRjYTk2NzNjZWU5NzU1YmM2YWZiZmZmOWJkYzk2ZWUKHwjMweGVhM3yBRDrsdetBhjvMSAMMPLWkKwGOAZA9AcaAmhsIiA0NzZiOTc3ZWFhNjA4YzcwNWE1NDI2ZjE4OGEwNWZiNg; ssid_ucp_sso_v1=1.0.0-KDE4ZGFmZTM3NzRjYTk2NzNjZWU5NzU1YmM2YWZiZmZmOWJkYzk2ZWUKHwjMweGVhM3yBRDrsdetBhjvMSAMMPLWkKwGOAZA9AcaAmhsIiA0NzZiOTc3ZWFhNjA4YzcwNWE1NDI2ZjE4OGEwNWZiNg; uid_tt=a334b72379cf78180beda9c260d55c30; uid_tt_ss=a334b72379cf78180beda9c260d55c30; sid_tt=79bb45853d60e3ced84db3049a58c633; sessionid=79bb45853d60e3ced84db3049a58c633; sessionid_ss=79bb45853d60e3ced84db3049a58c633; s_v_web_id=verify_lrx08u2n_Nu35hawr_p7MZ_4Ct8_8C9c_pws71K7R11UG; LOGIN_STATUS=1; _bd_ticket_crypt_doamin=2; _bd_ticket_crypt_cookie=6f8775eda197293f18c44a5cd7d7c8a3; __security_server_data_status=1; store-region=cn-hn; store-region-src=uid; sid_guard=79bb45853d60e3ced84db3049a58c633%7C1706416379%7C5183987%7CThu%2C+28-Mar-2024+04%3A32%3A46+GMT; sid_ucp_v1=1.0.0-KDc5NWM5MjczM2FlNmU0OGIyMWM1MTRlZGVkOTM4YjBlZjc4OTYxNTYKGwjMweGVhM3yBRD7sdetBhjvMSAMOAZA9AdIBBoCbHEiIDc5YmI0NTg1M2Q2MGUzY2VkODRkYjMwNDlhNThjNjMz; ssid_ucp_v1=1.0.0-KDc5NWM5MjczM2FlNmU0OGIyMWM1MTRlZGVkOTM4YjBlZjc4OTYxNTYKGwjMweGVhM3yBRD7sdetBhjvMSAMOAZA9AdIBBoCbHEiIDc5YmI0NTg1M2Q2MGUzY2VkODRkYjMwNDlhNThjNjMz; odin_tt=769421b8656ac9cd6a12b294e1f55d72d07809f2fe75fa89b127053d4044c8cb3e023278113004ff3cfae4b93aecf34d; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCSVFYalN0YlFpOGhTWTNMVkRoTDhucmc2UjhNaEVsamVIWCtNNjZIb21LYmFIZUpWaEhLWUtNeU1CbEc4QWZRN0pOYlUwaTVvUUJMV0loc3ZhckFjZ2c9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoxfQ%3D%3D; douyin.com; xg_device_score=6.298570490069532; device_web_cpu_core=2; device_web_memory_size=8; IsDouyinActive=true; home_can_add_dy_2_desktop=%220%22; dy_swidth=1440; dy_sheight=900; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1440%2C%5C%22screen_height%5C%22%3A900%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A2%2C%5C%22device_memory%5C%22%3A8%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A100%7D%22; csrf_session_id=697e1296bfa331d6b5008e35cacea7df";
//    private static String cookie3 = "ttwid=1%7CJDb7IvamnN7rHCt_1VUfum2rtLKZCldBbWjMyFnop1E%7C1706416334%7Ce9fbf367cb6a2663b0d2558f1393d6e23e46a93668f7bedbf2c5b68579474ec4; douyin.com; device_web_cpu_core=2; device_web_memory_size=8; home_can_add_dy_2_desktop=%220%22; dy_swidth=1440; dy_sheight=900; csrf_session_id=b3ff71ee5a5cb2afdb045b56e3109270; FORCE_LOGIN=%7B%22videoConsumedRemainSeconds%22%3A180%7D; strategyABtestKey=%221706416345.704%22; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Afalse%2C%22volume%22%3A0.5%7D; passport_csrf_token=0a2a2f64aad5c4a7673a68081639db5f; passport_csrf_token_default=0a2a2f64aad5c4a7673a68081639db5f; bd_ticket_guard_client_web_domain=2; ttcid=6e7aac6326a842e6854aff99a0f8ea5b15; passport_assist_user=ClBMtsyFzQNR-amjZZ9U9tTi5XfummxzvhL2IjltZ1lvvgsOKcWZNJEvAQlU8qENuzF5HKj7H_atgTPpbCjKK-wLOVTIBVjosMQADIPa-gPolRpKCjzJgS_xpbQbarQKFIPkReIeqpvxP67Wrogh8aRwZE2tUqwK99tPrbllUO_j8aQlKat2AM_5wvkywXpgWAIQh-3HDRiJr9ZUIAEiAQO91PSk; n_mh=9-mIeuD4wZnlYrrOvfzG3MuT6aQmCUtmr8FxV8Kl8xY; sso_uid_tt=dbe0d9d60d866d72bb067aa8d3ceeb0b; sso_uid_tt_ss=dbe0d9d60d866d72bb067aa8d3ceeb0b; toutiao_sso_user=476b977eaa608c705a5426f188a05fb6; toutiao_sso_user_ss=476b977eaa608c705a5426f188a05fb6; sid_ucp_sso_v1=1.0.0-KDE4ZGFmZTM3NzRjYTk2NzNjZWU5NzU1YmM2YWZiZmZmOWJkYzk2ZWUKHwjMweGVhM3yBRDrsdetBhjvMSAMMPLWkKwGOAZA9AcaAmhsIiA0NzZiOTc3ZWFhNjA4YzcwNWE1NDI2ZjE4OGEwNWZiNg; ssid_ucp_sso_v1=1.0.0-KDE4ZGFmZTM3NzRjYTk2NzNjZWU5NzU1YmM2YWZiZmZmOWJkYzk2ZWUKHwjMweGVhM3yBRDrsdetBhjvMSAMMPLWkKwGOAZA9AcaAmhsIiA0NzZiOTc3ZWFhNjA4YzcwNWE1NDI2ZjE4OGEwNWZiNg; passport_auth_status=8a1c7b289be7adeb5d98dbd450ed1daf%2C; passport_auth_status_ss=8a1c7b289be7adeb5d98dbd450ed1daf%2C; uid_tt=a334b72379cf78180beda9c260d55c30; uid_tt_ss=a334b72379cf78180beda9c260d55c30; sid_tt=79bb45853d60e3ced84db3049a58c633; sessionid=79bb45853d60e3ced84db3049a58c633; sessionid_ss=79bb45853d60e3ced84db3049a58c633; __ac_nonce=065b5d8ec00f13ecb7d03; s_v_web_id=verify_lrx08u2n_Nu35hawr_p7MZ_4Ct8_8C9c_pws71K7R11UG; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1440%2C%5C%22screen_height%5C%22%3A900%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A2%2C%5C%22device_memory%5C%22%3A8%2C%5C%22downlink%5C%22%3A6.7%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A50%7D%22; LOGIN_STATUS=1; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A0%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A1%7D%22; _bd_ticket_crypt_doamin=2; _bd_ticket_crypt_cookie=6f8775eda197293f18c44a5cd7d7c8a3; __security_server_data_status=1; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCSVFYalN0YlFpOGhTWTNMVkRoTDhucmc2UjhNaEVsamVIWCtNNjZIb21LYmFIZUpWaEhLWUtNeU1CbEc4QWZRN0pOYlUwaTVvUUJMV0loc3ZhckFjZ2c9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoxfQ%3D%3D; passport_fe_beating_status=true; store-region=cn-hn; store-region-src=uid; sid_guard=79bb45853d60e3ced84db3049a58c633%7C1706416379%7C5183987%7CThu%2C+28-Mar-2024+04%3A32%3A46+GMT; sid_ucp_v1=1.0.0-KDc5NWM5MjczM2FlNmU0OGIyMWM1MTRlZGVkOTM4YjBlZjc4OTYxNTYKGwjMweGVhM3yBRD7sdetBhjvMSAMOAZA9AdIBBoCbHEiIDc5YmI0NTg1M2Q2MGUzY2VkODRkYjMwNDlhNThjNjMz; ssid_ucp_v1=1.0.0-KDc5NWM5MjczM2FlNmU0OGIyMWM1MTRlZGVkOTM4YjBlZjc4OTYxNTYKGwjMweGVhM3yBRD7sdetBhjvMSAMOAZA9AdIBBoCbHEiIDc5YmI0NTg1M2Q2MGUzY2VkODRkYjMwNDlhNThjNjMz; msToken=xlbE6pzJLNispRzKQkdrfVaFD-ataZH09qbBAj8OHjJVKxkvLz4N9R3vS_5AQvauSSOYKQRIo_qGW2fRZfv9mRfC18UrA3cFTOvH6NK6fNe2EZnEMQ==; publish_badge_show_info=%220%2C0%2C0%2C1706416379894%22; IsDouyinActive=true; tt_scid=7teRXZbB9FS-mpTvc..k4.yIgvBwLiGoM5YHIT0hjTxO2V4ZdMrC4zqFJVHuFl9A7eed; download_guide=%220%2F%2F1%22; odin_tt=69ccc86e212f61e8ae4cc9a5b99afdd02383b5b3fdfcbcccc6654b2ef061249dd6b1f9db4b6c7e0c4a5ab345ba0dc078; msToken=gXhs9ycWzk1bx8NRgDKNxSWtCNTEa0S1nJHSvyAj9fTvdNAYI6rXc2BTCUmdlZr26T8eC9gw1d-apT32PiucFMlaJgNFUZxlgltcBw28jNbGDzixIw==";
//
//    private static String cookie4 = "ttwid=1%7CwSi-uH90_Ck7IvDL5uQsboOGZLRZyiCrXcPXK_T3DeE%7C1706449752%7C18c7d8848c1dea1f1d4474ca5db48ae711a7ec737db4770e53e8085f655b4eeb; douyin.com; device_web_cpu_core=2; device_web_memory_size=8; dy_swidth=1440; dy_sheight=900; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1440%2C%5C%22screen_height%5C%22%3A900%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A2%2C%5C%22device_memory%5C%22%3A8%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A50%7D%22; FORCE_LOGIN=%7B%22videoConsumedRemainSeconds%22%3A180%7D; csrf_session_id=b3ff71ee5a5cb2afdb045b56e3109270; strategyABtestKey=%221706449756.461%22; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; xgplayer_user_id=599042122894; passport_csrf_token=f73313a98f3712f3858ef5e405ea6c01; passport_csrf_token_default=f73313a98f3712f3858ef5e405ea6c01; bd_ticket_guard_client_web_domain=2; ttcid=863a107af8ad4526a07bcd5abe30f8de28; passport_assist_user=Ck5Icga0vzzsxRFFhgPF6wfXGtWyOXYTMZ1ETOskAg0Utsxsrw9NLRbZLyqJFVGjCwhobFSrY6TaKhEXFxLq-OmW1Hp-hL2mHVYTMVH1oHsaSgo8zIFZErmnfqj6wveZJmFPc3wWdzkmjF6w8n2qwzL_4_mGUM9VPpndaqBOPdv_R0zC-uchGJ4VixoiJrpCENPvxw0Yia_WVCABIgEDlA8pSQ%3D%3D; n_mh=9-mIeuD4wZnlYrrOvfzG3MuT6aQmCUtmr8FxV8Kl8xY; sso_uid_tt=637aaeef2467b092ffc10882cad08633; sso_uid_tt_ss=637aaeef2467b092ffc10882cad08633; toutiao_sso_user=97060c7ede9ac7fc405a911f87fd20c0; toutiao_sso_user_ss=97060c7ede9ac7fc405a911f87fd20c0; sid_ucp_sso_v1=1.0.0-KDk0N2I4ODYxMWUyOGU4ZTE4YTlkOGMwZjYxNGIwYTAzMDM5NjU1ZDgKHgjwusCtts1SEIe32a0GGO8xIAww3rbZrQY4BkD0BxoCaGwiIDk3MDYwYzdlZGU5YWM3ZmM0MDVhOTExZjg3ZmQyMGMw; ssid_ucp_sso_v1=1.0.0-KDk0N2I4ODYxMWUyOGU4ZTE4YTlkOGMwZjYxNGIwYTAzMDM5NjU1ZDgKHgjwusCtts1SEIe32a0GGO8xIAww3rbZrQY4BkD0BxoCaGwiIDk3MDYwYzdlZGU5YWM3ZmM0MDVhOTExZjg3ZmQyMGMw; passport_auth_status=e01d7b339e54bc62e4b3b72b7d5e8659%2C; passport_auth_status_ss=e01d7b339e54bc62e4b3b72b7d5e8659%2C; uid_tt=ca926eccf1591183e555a041a3eaf201; uid_tt_ss=ca926eccf1591183e555a041a3eaf201; sid_tt=6583f909a4b5f197bdee774883addd73; sessionid=6583f909a4b5f197bdee774883addd73; sessionid_ss=6583f909a4b5f197bdee774883addd73; __ac_nonce=065b65b88009ca4cfbd52; s_v_web_id=verify_lrxk5hgz_n6v7uwDU_mo2L_4TgS_8IWo_Ld2kOcznMSrt; LOGIN_STATUS=1; passport_fe_beating_status=true; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A1%7D%22; msToken=Gi9Fzh-djq-l_LMMFNp4T2bzyT0aEVx1iBXHZHGhfOU5qe_NU-7lcIrmgfgRpA4KXoM82UE23kNfRwAJYYST28Iy1iOJnd7FjCEGUvhVMJ-Zz5Q_oQ==; _bd_ticket_crypt_doamin=2; _bd_ticket_crypt_cookie=588a49850d432123c470b1781ffb6e33; __security_server_data_status=1; xg_device_score=6.237908015090987; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCRDBnTE8xL25rR056UnkwaDFNNVRYVDV1bFd5c3hNN2UxNFZ1WTdVdk1LWnhPU2ZPRTZhQzVpaEtidWZReFM3SERyVnVLNTltSlQ1L2wxY0pZMHdYakU9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoxfQ%3D%3D; publish_badge_show_info=%220%2C0%2C0%2C1706449818751%22; IsDouyinActive=true; sid_guard=6583f909a4b5f197bdee774883addd73%7C1706449819%7C5183983%7CThu%2C+28-Mar-2024+13%3A50%3A02+GMT; sid_ucp_v1=1.0.0-KDQ4MGMwYzljNGRkNTBmM2JlYjMzM2M2MTE5YjMyZjE0MTIzZjE5NjIKGgjwusCtts1SEJu32a0GGO8xIAw4BkD0B0gEGgJobCIgNjU4M2Y5MDlhNGI1ZjE5N2JkZWU3NzQ4ODNhZGRkNzM; ssid_ucp_v1=1.0.0-KDQ4MGMwYzljNGRkNTBmM2JlYjMzM2M2MTE5YjMyZjE0MTIzZjE5NjIKGgjwusCtts1SEJu32a0GGO8xIAw4BkD0B0gEGgJobCIgNjU4M2Y5MDlhNGI1ZjE5N2JkZWU3NzQ4ODNhZGRkNzM; store-region=cn-hn; store-region-src=uid; tt_scid=Vr4C1UJ7kodPykBmPZORlXgO52cTEYt7HMSkD3MJjXS7.GaxIOKZlGmXq1QUg9FHcf8f; odin_tt=93eab5a19a62a7dd31ea87005c41de8bc096bbad05a00b33d5615d50d097435afdd4b3ecbdc5059d3857354d85a7cc6b; my_rd=2; home_can_add_dy_2_desktop=%221%22; msToken=plf0AmYU43Q7M7uxq0JFmOXfKUW5qCfABX-FRx4QMaW9wfFhFE7ZWRejpjMY3g1ywRMtkdLGRr9IO4sdN0lGHpBCUzZ04gdFp1JBDikvIJzAXduQuw==";
    static List<String> cookies = new ArrayList<String>(){
        {
            this.add(cookie1);
//            this.add(cookie2);
//            this.add(cookie3);
//            this.add(cookie4);
        }
    };

    /**
     * 根据搜索词获取搜索所有视频
     * @param url
     * @param param
     * @return
     */
    public static String doGetAwemeAll(String url, LinkedHashMap<String, String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            uri = URI.create(uri.toString().replaceAll("%2B","+").replaceAll(URLEncoder.encode(param.get("keyword")),param.get("keyword")));
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
            httpGet.addHeader("Cookie","ttwid=1%7CmEcRHKUaPhVpQOZEL60Q8CEAaXynWuiVoLDOs9G_B3w%7C1710580169%7C540f9f30ba4874beed00cdae4e028102989f78210724c4eb92ec28c87647f5a2; ");
            httpGet.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
            httpGet.addHeader("referer","https://www.douyin.com/search/%E5%9B%A2%E8%B4%AD%E5%BC%80%E9%80%9A?aid=7e05abe7-38db-410e-b4f8-db770dc29d28&publish_time=0&sort_type=0&source=search_history&type=general");

            Header[] cookies = httpGet.getHeaders("Cookie");
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                resultString = EntityUtils.toString(response.getEntity(), "UTF-8");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return resultString;
    }

    public static String doGetCookie(String url, LinkedHashMap<String, String> param) throws InterruptedException {
        String resultString = doGet(url, param);
//        if (resultString.equals("")) {
//            List<String> okCookie = new ArrayList<>();
//            okCookie.add(cookie);
//            for (String cook : cookies) {
//                for (String okCook : okCookie) {
//                    if (cookie.equals(okCook)) {
//                        continue;
//                    }
//                }
//                cookie = cook;
//                okCookie.add(cook);
//                String s = doGet(url, param);
//                if (s.equals("")) {
//                    continue;
//                }else {
//                    return s;
//                }
//            }
//        }
        return resultString;
    }
    /**
     * 发送get请求
     *
     * @param url   请求URL
     * @param param 请求参数 key:value url携带参数 或者无参可不填
     * @return
     */

    public static String doGet(String url, LinkedHashMap<String, String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
//            httpGet.addHeader("Cookie",cookie);
//            httpGet.addHeader("Cookie","ttwid=1%7CUKu4XYbzjoTOYp6JmyRT7U-S8DLcHIdYXjO0gMLSvVE%7C1706413465%7C71963f5dc3996eb3efebbc95c6896b0450d85729a1912d75ca59717250eb6f3e; passport_csrf_token=9828a703500b512f39e80a732a0a4d79; passport_csrf_token_default=9828a703500b512f39e80a732a0a4d79; bd_ticket_guard_client_web_domain=2; n_mh=g_234dBqG3rVaLEsBLwlQdue2t-H6Uf-VXKDkX8hwus; s_v_web_id=verify_lrwyjh40_XdvWZLze_52Vr_4pLS_AZmH_0fYPaSJty0L6; _bd_ticket_crypt_doamin=2; __security_server_data_status=1; store-region=cn-hn; store-region-src=uid; d_ticket=6805829b52cd642d8b573c5976bd0bf742f76; douyin.com; device_web_cpu_core=2; device_web_memory_size=8; dy_swidth=1680; dy_sheight=1050; csrf_session_id=7c47fb05c5f482d91d4771040402d745; download_guide=%223%2F20240306%2F0%22; pwa2=%220%7C0%7C3%7C0%22; FORCE_LOGIN=%7B%22videoConsumedRemainSeconds%22%3A180%7D; passport_assist_user=CkFFelSn7tm6A5OhQgzl5By80Hu__8f5tRww8q4AW4_odlPc_yFS2cyp4ofocFWppcMAtVorjI6VI1ujBezJ28Uc2RpKCjzL_gLJDubs1E2jcsZICQDF1dSLuacVfDbE-X88Dt6vJs_Fy8rOiFm06siXjFJU2Y_7HMTo6f768tC8Xi0QpJnLDRiJr9ZUIAEiAQMDliDX; sso_uid_tt=2bf0f93ad658805f6aaa17cbcd83c577; sso_uid_tt_ss=2bf0f93ad658805f6aaa17cbcd83c577; toutiao_sso_user=d475aa9934f13a864828584262401c78; toutiao_sso_user_ss=d475aa9934f13a864828584262401c78; sid_ucp_sso_v1=1.0.0-KDQ1OTNlMzg0MTExODA1MzAxOGMwODJjZjAwZmU3Zjg1OGZkYTkzODAKIQip1NCGz8zaBBC_9J-vBhjvMSAMMKSbvKoGOAVA-wdIAxoCaGwiIGQ0NzVhYTk5MzRmMTNhODY0ODI4NTg0MjYyNDAxYzc4; ssid_ucp_sso_v1=1.0.0-KDQ1OTNlMzg0MTExODA1MzAxOGMwODJjZjAwZmU3Zjg1OGZkYTkzODAKIQip1NCGz8zaBBC_9J-vBhjvMSAMMKSbvKoGOAVA-wdIAxoCaGwiIGQ0NzVhYTk5MzRmMTNhODY0ODI4NTg0MjYyNDAxYzc4; uid_tt=4cc7d33bcf1b4ab004992e2c995e5093; uid_tt_ss=4cc7d33bcf1b4ab004992e2c995e5093; sid_tt=fd62a084e93812f9428d6666fdaee591; sessionid=fd62a084e93812f9428d6666fdaee591; sessionid_ss=fd62a084e93812f9428d6666fdaee591; LOGIN_STATUS=1; _bd_ticket_crypt_cookie=f2bddee1c40af74703cec47cb1f2317c; sid_guard=fd62a084e93812f9428d6666fdaee591%7C1709701701%7C5183997%7CSun%2C+05-May-2024+05%3A08%3A18+GMT; sid_ucp_v1=1.0.0-KGI4YmRmOGI4NDU3MmE4ZTUwNTZkMTgxODY3ODczOTE0NWMwOGZlZjYKGwip1NCGz8zaBBDF9J-vBhjvMSAMOAVA-wdIBBoCbGYiIGZkNjJhMDg0ZTkzODEyZjk0MjhkNjY2NmZkYWVlNTkx; ssid_ucp_v1=1.0.0-KGI4YmRmOGI4NDU3MmE4ZTUwNTZkMTgxODY3ODczOTE0NWMwOGZlZjYKGwip1NCGz8zaBBDF9J-vBhjvMSAMOAVA-wdIBBoCbGYiIGZkNjJhMDg0ZTkzODEyZjk0MjhkNjY2NmZkYWVlNTkx; __ac_signature=_02B4Z6wo00f01vXJPRwAAIDDG-z547703cr16TmAANin7mxmtLJnjgLNMeIfGCbbA2Jf9nl7bJZ.LXzx9FOq3O2MBy8h76n4eT3.Ct-Z6GiRqPhHsDoNidP1ldecoTCqi5rrzk-0vHMYbUAT02; odin_tt=eeec388d009cbb87258b94b59750cc2e668b41ed5a8f95c70074af758e32cd860176d0355443de6bcb8a1a874902300ddcfece16cb0263a04eb359a69d2eb8b1; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1680%2C%5C%22screen_height%5C%22%3A1050%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A2%2C%5C%22device_memory%5C%22%3A8%2C%5C%22downlink%5C%22%3A1.5%2C%5C%22effective_type%5C%22%3A%5C%223g%5C%22%2C%5C%22round_trip_time%5C%22%3A300%7D%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAA0499gcV3rQlEonr-WJCvmvP0RtqVsQf6DtgfcLPklcpo5kwanRDdhJ3q18_7Lgh_%2F1709827200000%2F0%2F1709801325830%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTlYrbDNlNnhpMzR4UEF2RE43ZVpLWWxCK1JLMTUzK1BNdDJrZk9WK3o1bGgrcVUvYWlBcmtRb2E2VFlKNU5rYXhMOVNnanVQQlI3U2JuSTFsZWEwelE9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoxfQ%3D%3D; strategyABtestKey=%221709801326.397%22; home_can_add_dy_2_desktop=%221%22; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A1%7D%22; msToken=bbme3h8QoMFfA1UhBYa-R1v8IWQISvHOEcGRB8jwaFHZ2li3Q2WrEjE1D3CAQ5xyBlAUMIZwC3a0irEIVpZ0Y84By1CmgtMhCDH46gWZ2tD4PlVllzX8ACxf9O2F; passport_fe_beating_status=true; IsDouyinActive=true; publish_badge_show_info=%220%2C0%2C0%2C1709801333645%22; tt_scid=24XAeuixaah44tIj1GeT8psfO1cx5hINRby1URrUWRejRZMDZ903G2ddzxUY15EDbb3a; xg_device_score=4.699411764705882; msToken=ATVCbdTwZyUHPu26j-KbMsmt2RQViilhvtpP9QyA1pDnGIgJfMemEnngXlZS93-rfjHxtZIeGVxAhdilwNR7uYnS-8-xE_fZeBPv0e2gH326xdA-Ata1b5HRgyeg");
            httpGet.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
            Header[] cookies = httpGet.getHeaders("Cookie");
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                resultString = EntityUtils.toString(response.getEntity(), "UTF-8");

            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return resultString;

    }

    public static String doAllGet(String url, Map<String, String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
            Header[] cookies = httpGet.getHeaders("Cookie");
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                resultString = EntityUtils.toString(response.getEntity(), "UTF-8");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return resultString;
    }

    public static String doMsgGetCookie(String url, Map<String, String> param) throws InterruptedException {
        String resultString = doMsgGet(url, param);
        if (resultString.equals("")) {
            List<String> okCookie = new ArrayList<>();
            okCookie.add(cookie);
            for (String cook : cookies) {
                for (String okCook : okCookie) {
                    if (cookie.equals(okCook)) {
                        continue;
                    }
                }
                cookie = cook;
                okCookie.add(cook);
                String s = doMsgGet(url, param);
                if (s.equals("")) {
                    continue;
                }else {
                    return s;
                }
            }
        }
        return resultString;
    }

    public static String doMsgGet(String url, Map<String, String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            uri = URI.create(uri.toString().replace("%2B","+").replace("%3D","="));
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
            httpGet.addHeader("Cookie",cookie);
            httpGet.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
            httpGet.addHeader("referer","https://www.douyin.com/search/%E5%9B%A2%E8%B4%AD%E5%BC%80%E9%80%9A?aid=7e05abe7-38db-410e-b4f8-db770dc29d28&publish_time=0&sort_type=0&source=search_history&type=general");
            Header[] cookies = httpGet.getHeaders("Cookie");
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                resultString = EntityUtils.toString(response.getEntity(), "UTF-8");
            }
        } catch (Exception e) {
            throw new RuntimeException("请求异常");
//            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
//                e.printStackTrace();
            }
        }

        return resultString;
    }

    public static String doAuthorGet(String url, Map<String, String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            uri = URI.create(uri.toString().replace("%2B","+").replace("%3D","="));
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
            httpGet.addHeader("Cookie", "ttwid=1%7C6mtsb_WIsYuP6hTArWD0hpBkMbVYLzlflMn5x21osHE%7C1718367504%7C9db5987929df59d8a76860e6831c487d9efe2172b1fff7637c858292746411c7;");
            httpGet.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
            httpGet.addHeader("referer","https://www.douyin.com/search/%E5%9B%A2%E8%B4%AD%E5%BC%80%E9%80%9A?aid=7e05abe7-38db-410e-b4f8-db770dc29d28&publish_time=0&sort_type=0&source=search_history&type=general");
            Header[] cookies = httpGet.getHeaders("Cookie");
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                resultString = EntityUtils.toString(response.getEntity(), "UTF-8");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return resultString;
    }

    public static String doMsgGetXhs(String url, Map<String, String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);
            if (param != null) {
                for (String key : param.keySet()) {
                    builder.addParameter(key, param.get(key));
                }
            }
            URI uri = builder.build();
            uri = URI.create(uri.toString().replace("%2B","+").replace("%3D","="));
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
            String xs = XiaoHongUtil.getCommentXs(param.toString().replaceAll("\\{","").replaceAll("\\}","").replaceAll(", ","&"));
            httpGet.addHeader("X-S",xs);
            httpGet.addHeader("Cookie",XiaoHongUtil.cookie);
            Header[] cookies = httpGet.getHeaders("Cookie");
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                resultString = EntityUtils.toString(response.getEntity(), "UTF-8");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return resultString;
    }

    /**
     * 无参数get请求
     * @param url
     * @return
     */
    public static String doGet(String url) {
        return doGet(url, null);
    }

    public static String doPost(String url, JSONObject param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            // 创建Http Post请求
            HttpPost httpPost = new HttpPost(url);
            // 创建参数列表
            httpPost.addHeader("Cookie","__puno__=54C164A2D5FC11F459ECA3B01BEEE0F4; AGL_USER_ID=db734d71-3eae-45ef-a4cf-c313aee4b238; new_close-3=100; new_close-4=100; PHPSESSID=aphkgs7t1lls9rhr7c7qeft074; searchcomefromid=45434; bd_ocpc=https%3A%2F%2Fwww.zuhaowan.com%2Fzuhao%2Ftj%2F45434%2F%3Fbd_vid%3D8531048186374045200%7C%7C1725716522; Qs_lvt_470497=1722291143%2C1722326655%2C1722326687%2C1722703534%2C1725716522; Hm_lvt_bed4c82ceb65d9a6cb7032125195648c=1725716523; HMACCOUNT=90BA464807E0F78A; Hm_lvt_e4e4ed899c525f81b649490c283bbca7=1725716523; nouid=66dc582ad79e98892; mediav=%7B%22eid%22%3A%22396566%22%2C%22ep%22%3A%22%22%2C%22vid%22%3A%22%23bMoMB%3C19d96YDmnZyzy%22%2C%22ctn%22%3A%22%22%2C%22vvid%22%3A%22%23bMoMB%3C19d96YDmnZyzy%22%2C%22_mvnf%22%3A1%2C%22_mvctn%22%3A0%2C%22_mvck%22%3A0%2C%22_refnf%22%3A0%7D; loginPop=1; homePopup=1; _search_cf_=45434; stamp=5b7f337aebe146b065f5beb5b91db855; stampu=C13606D209E42DC3CFE295775A8FFEF480BCAE575A9B20A90287D2E43EF7C78C26CA1EBDAD8C3F25DBC45BC37F50D0213EAB486F49E81E150B34E949192C5F020648DC97D4689275B793F2A896A9406B9EA6CEC9E5157025236F0E1F0ACE538E82478E114FFCB27C1BD4E7F7EC0EC3290F001C078D2CE6F1E2AED95C0A7745FFA094158E218E4DF5C11801CDF88B376E82630AAD3AB0883D7101C00069493266738D6B9A476A4556FE17D5741CA0BBE3C94A32B0F35A3D9F7CDAD0; ss_user_info=eyJ1aWQiOiIxODc5OTEwNDM4Iiwic3Nfamt4X3VzZXJtb25leSI6IjEwMDErbVlZbHlVaVR6c3cxUEpuUTdQOVNlUT09Iiwic3Nfamt4X3VzZXJkam1vbmV5IjoiMTAwMSt3YmVvU3VMQXFcL3MyS0laN1VVK3ViUT09Iiwic3Nfamt4X3VzZXJuYW1lIjoiIiwic3Nfamt4X3VzZXJjYXJkIjoiMTAwMStRTEpHNTZkb0hQY0dRTnloWUp0d0cwVVlPVHIrWW1TcndjbFlXQVZJUytZPSIsInNzX2preF91c2VyaWQiOiIxMDAxK1RMcldvNU5KXC9reUN3Q2huSGdnb253PT0iLCJzc19qa3hfdXNlcnBob25lIjoiMTAwMStJVzVEeHBtSGpLa2tVbkMwdFwvTGJodz09Iiwic3Nfamt4X3VzZXJxcSI6IiIsImpreF91c2Vyc3RhdHVzIjoxLCJ1c2VyX29yZGVyX3N0YXR1cyI6MH0%3D; __pu__=5BC77F9286E519DE08A1A1FC18E8E5; CENTER_TO=1; Hm_lpvt_bed4c82ceb65d9a6cb7032125195648c=1725716616; Hm_lpvt_e4e4ed899c525f81b649490c283bbca7=1725716616; Qs_pv_470497=4374591022648568300%2C3269107101628340000%2C2764324801064880600%2C696521565544311400%2C964746254489293000");
            httpPost.addHeader("Content-Type","application/x-www-form-urlencoded;charset=utf-8");
//请求参数转JOSN字符串
            StringEntity entity = new StringEntity(param.toString(), "UTF-8");
            entity.setContentType("application/x-www-form-urlencoded; charset=UTF-8");

            httpPost.setEntity(entity);
            // 执行http请求
            response = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(response.getEntity(), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        return resultString;
    }

    private static List<NameValuePair> getNameValuePairList(Map<String, String> map) {
        List<NameValuePair> list = new ArrayList<>();
        for(String key : map.keySet()) {
            list.add(new BasicNameValuePair(key,map.get(key)));
        }

        return list;
    }
    public static String post(Map<String, String> map, String url, Map<String, String> headerMap, String contentType) throws Exception{
        CloseableHttpClient httpclient = HttpClientBuilder.create().build();
        HttpPost post = new HttpPost(url);
        CloseableHttpResponse  response = null;
        InputStream in = null;
        BufferedReader br = null;
        String result = "";
        try {
            List<NameValuePair> nameValuePairs = getNameValuePairList(map);
            UrlEncodedFormEntity urlEncodedFormEntity = new UrlEncodedFormEntity(nameValuePairs, "UTF-8");
            /*发送json数据需要设置contentType*/
            urlEncodedFormEntity.setContentType(contentType);
            post.setEntity(urlEncodedFormEntity);
            post.setHeader("Content-Type", contentType);
            post.setHeader("Cookie", "__puno__=54C164A2D5FC11F459ECA3B01BEEE0F4; AGL_USER_ID=db734d71-3eae-45ef-a4cf-c313aee4b238; new_close-3=100; new_close-4=100; PHPSESSID=aphkgs7t1lls9rhr7c7qeft074; bd_ocpc=https%3A%2F%2Fwww.zuhaowan.com%2Fzuhao%2Ftj%2F45434%2F%3Fbd_vid%3D8531048186374045200%7C%7C1725716522; Qs_lvt_470497=1722291143%2C1722326655%2C1722326687%2C1722703534%2C1725716522; Hm_lvt_bed4c82ceb65d9a6cb7032125195648c=1725716523; HMACCOUNT=90BA464807E0F78A; Hm_lvt_e4e4ed899c525f81b649490c283bbca7=1725716523; nouid=66dc582ad79e98892; mediav=%7B%22eid%22%3A%22396566%22%2C%22ep%22%3A%22%22%2C%22vid%22%3A%22%23bMoMB%3C19d96YDmnZyzy%22%2C%22ctn%22%3A%22%22%2C%22vvid%22%3A%22%23bMoMB%3C19d96YDmnZyzy%22%2C%22_mvnf%22%3A1%2C%22_mvctn%22%3A0%2C%22_mvck%22%3A0%2C%22_refnf%22%3A0%7D; loginPop=1; _search_cf_=45434; stamp=5b7f337aebe146b065f5beb5b91db855; stampu=C13606D209E42DC3CFE295775A8FFEF480BCAE575A9B20A90287D2E43EF7C78C26CA1EBDAD8C3F25DBC45BC37F50D0213EAB486F49E81E150B34E949192C5F020648DC97D4689275B793F2A896A9406B9EA6CEC9E5157025236F0E1F0ACE538E82478E114FFCB27C1BD4E7F7EC0EC3290F001C078D2CE6F1E2AED95C0A7745FFA094158E218E4DF5C11801CDF88B376E82630AAD3AB0883D7101C00069493266738D6B9A476A4556FE17D5741CA0BBE3C94A32B0F35A3D9F7CDAD0; ss_user_info=eyJ1aWQiOiIxODc5OTEwNDM4Iiwic3Nfamt4X3VzZXJtb25leSI6IjEwMDErbVlZbHlVaVR6c3cxUEpuUTdQOVNlUT09Iiwic3Nfamt4X3VzZXJkam1vbmV5IjoiMTAwMSt3YmVvU3VMQXFcL3MyS0laN1VVK3ViUT09Iiwic3Nfamt4X3VzZXJuYW1lIjoiIiwic3Nfamt4X3VzZXJjYXJkIjoiMTAwMStRTEpHNTZkb0hQY0dRTnloWUp0d0cwVVlPVHIrWW1TcndjbFlXQVZJUytZPSIsInNzX2preF91c2VyaWQiOiIxMDAxK1RMcldvNU5KXC9reUN3Q2huSGdnb253PT0iLCJzc19qa3hfdXNlcnBob25lIjoiMTAwMStJVzVEeHBtSGpLa2tVbkMwdFwvTGJodz09Iiwic3Nfamt4X3VzZXJxcSI6IiIsImpreF91c2Vyc3RhdHVzIjoxLCJ1c2VyX29yZGVyX3N0YXR1cyI6MH0%3D; __pu__=5BC77F9286E519DE08A1A1FC18E8E5; CENTER_TO=1; Hm_lpvt_bed4c82ceb65d9a6cb7032125195648c=1725717027; Hm_lpvt_e4e4ed899c525f81b649490c283bbca7=1725717027; Qs_pv_470497=3269107101628340000%2C2764324801064880600%2C696521565544311400%2C964746254489293000%2C4346401576045049300");
            Set<Map.Entry<String, String>> headerEntries = headerMap.entrySet();
            for (Map.Entry<String, String> headerEntry:headerEntries){
                post.setHeader(headerEntry.getKey(), headerEntry.getValue());
            }
            response = httpclient.execute(post);
            in = response.getEntity().getContent();
            br = new BufferedReader(new InputStreamReader(in, "utf-8"));
            StringBuilder strber= new StringBuilder();
            String line = null;
            while((line = br.readLine())!=null){
                strber.append(line+'\n');
            }
            result = strber.toString();
            if(response.getStatusLine().getStatusCode()!= HttpStatus.SC_OK){
                if(StringUtils.isBlank(result)) result = "服务器异常";
                throw new Exception(result);
            }
            //System.out.println("返回数据="+result);
        } catch (Exception e) {
            //System.err.println("调用接口出错：：：：：：：：：：：："+e.getMessage());
            throw new Exception(e.getMessage());
        } finally {
            br.close();
            in.close();
            response.close();
            httpclient.close();
        }
        return result;
    }



    /**
     * 发送post 请求
     *
     * @param url  请求地址
     * @param json 请求参数
     * @return
     */
    public static String doPostJson(String url, String json) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            // 创建Http Post请求
            HttpPost httpPost = new HttpPost(url);
            // 创建请求内容
            StringEntity entity = new StringEntity(json, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
            // 执行http请求
            response = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(response.getEntity(), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        return resultString;
    }


    public static String doPostJsonXhsAwemeInfo(String url, String json) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            // 创建Http Post请求
            HttpPost httpPost = new HttpPost(url);
//            String xs = XiaoHongUtil.getAwemeInfoXs(json);
//            String xsCommon = XiaoHongUtil.getAwemeInfoXsCommon(xs);
//            httpPost.addHeader("X-S",xs);
//            httpPost.addHeader("X-S-Common",xsCommon);
//            httpPost.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Safari/537.36");
            httpPost.addHeader("Cookie",XiaoHongUtil.cookie);
            // 创建请求内容
            StringEntity entity = new StringEntity(json, ContentType.APPLICATION_JSON);
            httpPost.setEntity(entity);
            // 执行http请求
            response = httpClient.execute(httpPost);
            resultString = EntityUtils.toString(response.getEntity(), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        return resultString;
    }
}


