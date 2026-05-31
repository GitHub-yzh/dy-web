package com.dy.yzh.utils;


import com.alibaba.fastjson.JSONObject;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.apache.http.Header;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class HttpClientUtil {

    private static String cookie = "enter_pc_once=1; UIFID_TEMP=1095a6dff7695ad7d7bcf6d11c9f5d2a106aea3524d1e5d99f3ea5d6bdd89617c861a1aa03c180952ac4e5bef9595dd232ba008055def4fca59c72abe69d18913ff2dc3927616320531db1c2e338d0626e8446a032c7f8abfc72ce24929f57daae2416ee8248c6c3d0c4f3fcf078c53f; hevc_supported=true; bd_ticket_guard_client_web_domain=2; SEARCH_UN_LOGIN_PV_CURR_DAY=%7B%22date%22%3A1777646100910%2C%22count%22%3A2%7D; passport_assist_user=CkGCU_VbvOc7IuGOEoLcTU_eMoWgdNP7aZaKOrcBe9SgHoxooWa0dD3XtGLTwbgKfkZMw2iE06ur6inSwHrK5Z6W4RpKCjwAAAAAAAAAAAAAUF6taAy31QjkrZz1n0ucQOxEWeAy2rDn5xmXSHGAb2QGc6i8-YlmxUvQpYFBwAzWCWoQl6eQDhiJr9ZUIAEiAQMaO7iE; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; uid_tt=a5ba895ae63c660003ab877ca3adbfc2; uid_tt_ss=a5ba895ae63c660003ab877ca3adbfc2; sid_tt=c2d7caf2a50b672552f68c46f1ab4274; sessionid=c2d7caf2a50b672552f68c46f1ab4274; sessionid_ss=c2d7caf2a50b672552f68c46f1ab4274; is_staff_user=false; has_biz_token=false; _bd_ticket_crypt_cookie=509139c2e70fc5127e03ec6c59dd249d; __security_mc_1_s_sdk_sign_data_key_web_protect=90625c83-4d10-aec1; __security_mc_1_s_sdk_cert_key=e7acd27b-489b-93aa; __security_mc_1_s_sdk_crypt_sdk=9a23399c-4670-8ef4; __security_server_data_status=1; login_time=1777646116821; SEARCH_RESULT_LIST_TYPE=%22single%22; passport_csrf_token=5d961138685766f9e6c143894c2cd4bd; passport_csrf_token_default=5d961138685766f9e6c143894c2cd4bd; is_dash_user=1; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; my_rd=2; SelfTabRedDotControl=%5B%7B%22id%22%3A%227630781479996983348%22%2C%22u%22%3A13%2C%22c%22%3A0%7D%2C%7B%22id%22%3A%227486823069055453210%22%2C%22u%22%3A35%2C%22c%22%3A35%7D%5D; publish_badge_show_info=%221%2C0%2C0%2C1779806085893%22; sid_guard=c2d7caf2a50b672552f68c46f1ab4274%7C1779806092%7C5184000%7CSat%2C+25-Jul-2026+14%3A34%3A52+GMT; session_tlb_tag=sttt%7C4%7CwtfK8qULZyVS9oxG8atCdP_________qJCgLP37Qtn8-2x2Fn4-r44MlEacjQ_WSVorbx0X3Ma0%3D; sid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; ssid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; PhoneResumeUidCacheV1=%7B%221322036781136620%22%3A%7B%22time%22%3A1779985580224%2C%22noClick%22%3A1%7D%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EzMzYlMkMlMjJjbGllbnRIZWlnaHQlMjIlM0ExMjI1JTJDJTIyd2lkdGglMjIlM0EzMzYlMkMlMjJoZWlnaHQlMjIlM0ExMjI1JTJDJTIyZGV2aWNlUGl4ZWxSYXRpbyUyMiUzQTElMkMlMjJ1c2VyQWdlbnQlMjIlM0ElMjJNb3ppbGxhJTJGNS4wJTIwKFdpbmRvd3MlMjBOVCUyMDEwLjAlM0IlMjBXaW42NCUzQiUyMHg2NCklMjBBcHBsZVdlYktpdCUyRjUzNy4zNiUyMChLSFRNTCUyQyUyMGxpa2UlMjBHZWNrbyklMjBDaHJvbWUlMkYxNDguMC4wLjAlMjBTYWZhcmklMkY1MzcuMzYlMjIlN0Q=; playRecommendGuideTagCount=14; totalRecommendGuideTagCount=14; vdg_s=1; strategyABtestKey=%221780157027.865%22; ttwid=1%7CBVENgFlNYMIYjDpoGEY0vnWr0ygD3C5l6jhdeLVN6PM%7C1780157027%7Ca08df086cbc8b7c0406f1c7adb6a0ec6ec50b908607c993a0a6cf352322a7914; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; is_support_rtm_web_ts=1; IsDouyinActive=true; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1920%2C%5C%22screen_height%5C%22%3A1080%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A20%2C%5C%22device_memory%5C%22%3A32%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A250%7D%22; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F0%2F1780213862158%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F1780213262159%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTThPK3grYUZVK0ZacGxYanBXdkVnVXlxUEhYQUNpZzg1bmdWeUlMQVhjdEVCYTRYb3FjblA4aGs5RmZnL280RGVOVkp1Z3FLNXVlYXFjNHdRNDR6cHM9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; odin_tt=ab08932313581785a7507e8b6c8d282b6aac6f669823fa1a3d71c250636d72080b64fe30a8853e9a007d535499cbaf74830bb7d2a2e2168545c9bfd661b955b1; biz_trace_id=e4fd1ded; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e582729277672715a646971273f2763646976602729277f6b5a666475273f2763646976602729276d6a6e5a6b6a716c273f2763646976602729276c6b6f5a7f6367273f27636469766027292771273f27353535353237363437353d3234272927676c715a75776a716a666a69273f2763646976602778; bit_env=SXlVGWoGE3Xyovq4BihJIuB_xp2dLeCrBEUdA4LuGMCRFSqB-09pOqNZl74JkAF98Hcsxwcx4dp9d8bnrNM8KhaL9x8xnTP7CuTQnpldf9SRhWRa6lKnamMHPAwFuZq3voj9eS63iuqihhUTN1H8Zkzuli6eDpqhhh0D-p7qoUUz22Y-cME06-FQKC7sP1clj1AR0HrOtLU5iikyl8D512k0Ez4qxS7Uzj_NSntXOUHbXTp015fn9l23D3yIHg32bOaKTF0ZsaCNL7ct0zaAN2KYBSWrDC7jOYaftrHI9alpz8x2flGiC6aXl4PhOe0RcqoX7kT877VMg91DrMfFSW7JClUy7Qo1TqQpETwK0kFUL5RmT8mV_lbDiMSl-y1gsq2Z9OdD2w3VbHzmCONU5gTyApvesHlBKNqTV5iKJck3ehZqhbL352uXg1AQCjE0c9U5u-zE0-OalE1Wj5RMsZaqeziTtDuxH2VjiulenrZ44NA_d0o9rU-CZEgW4cjr; gulu_source_res=eyJwX2luIjoiYzI2YmJhYzE0ZTUwZDg3M2I0OGE2ZmEwMGJiODE4NzA5MzQ3N2ZhODY1MmFkYmNjODJkZDcyOWQxOTJhZjhlNCJ9; passport_auth_mix_state=fbqgzb51hz99fc82xlz8u05bk9wyvvmskzy2jbo00sfds9ya; bd_ticket_guard_client_data_v2=eyJyZWVfcHVibGljX2tleSI6IkJNOE8reCthRlUrRlpwbFhqcFd2RWdVeXFQSFhBQ2lnODVuZ1Z5SUxBWGN0RUJhNFhvcWNuUDhoazlGZmcvbzREZU5WSnVncUs1dWVhcWM0d1E0NHpwcz0iLCJ0c19zaWduIjoidHMuMi45ZGM3NGU2MmIxMGRhZTZlMzM5YmE0OTdkZDVmZWZjMDhiNTQ0OWU2NmRmNDM3YWVkNTgyNTI0OWQ1NTc3ZWVmYzRmYmU4N2QyMzE5Y2YwNTMxODYyNGNlZGExNDkxMWNhNDA2ZGVkYmViZWRkYjJlMzBmY2U4ZDRmYTAyNTc1ZCIsInJlcV9jb250ZW50Ijoic2VjX3RzIiwicmVxX3NpZ24iOiJRWHYyQWZDdkhoSGxFSUlXekY3ckhEUERHaU1KbE9zbzJiaFYxc0FaeXlFPSIsInNlY190cyI6IiNmbExuTU5hRE5vY3A2Qk5mV1BOTGhJeGRPYnp0Z2tqeFlVWVBzR0NkMSt1V2lFL3lIMFZRYXYrL244VkUifQ%3D%3D";
    private static String cookie1 = "enter_pc_once=1; UIFID_TEMP=1095a6dff7695ad7d7bcf6d11c9f5d2a106aea3524d1e5d99f3ea5d6bdd89617c861a1aa03c180952ac4e5bef9595dd232ba008055def4fca59c72abe69d18913ff2dc3927616320531db1c2e338d0626e8446a032c7f8abfc72ce24929f57daae2416ee8248c6c3d0c4f3fcf078c53f; hevc_supported=true; bd_ticket_guard_client_web_domain=2; SEARCH_UN_LOGIN_PV_CURR_DAY=%7B%22date%22%3A1777646100910%2C%22count%22%3A2%7D; passport_assist_user=CkGCU_VbvOc7IuGOEoLcTU_eMoWgdNP7aZaKOrcBe9SgHoxooWa0dD3XtGLTwbgKfkZMw2iE06ur6inSwHrK5Z6W4RpKCjwAAAAAAAAAAAAAUF6taAy31QjkrZz1n0ucQOxEWeAy2rDn5xmXSHGAb2QGc6i8-YlmxUvQpYFBwAzWCWoQl6eQDhiJr9ZUIAEiAQMaO7iE; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; uid_tt=a5ba895ae63c660003ab877ca3adbfc2; uid_tt_ss=a5ba895ae63c660003ab877ca3adbfc2; sid_tt=c2d7caf2a50b672552f68c46f1ab4274; sessionid=c2d7caf2a50b672552f68c46f1ab4274; sessionid_ss=c2d7caf2a50b672552f68c46f1ab4274; is_staff_user=false; has_biz_token=false; _bd_ticket_crypt_cookie=509139c2e70fc5127e03ec6c59dd249d; __security_mc_1_s_sdk_sign_data_key_web_protect=90625c83-4d10-aec1; __security_mc_1_s_sdk_cert_key=e7acd27b-489b-93aa; __security_mc_1_s_sdk_crypt_sdk=9a23399c-4670-8ef4; __security_server_data_status=1; login_time=1777646116821; SEARCH_RESULT_LIST_TYPE=%22single%22; passport_csrf_token=5d961138685766f9e6c143894c2cd4bd; passport_csrf_token_default=5d961138685766f9e6c143894c2cd4bd; is_dash_user=1; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; my_rd=2; SelfTabRedDotControl=%5B%7B%22id%22%3A%227630781479996983348%22%2C%22u%22%3A13%2C%22c%22%3A0%7D%2C%7B%22id%22%3A%227486823069055453210%22%2C%22u%22%3A35%2C%22c%22%3A35%7D%5D; publish_badge_show_info=%221%2C0%2C0%2C1779806085893%22; sid_guard=c2d7caf2a50b672552f68c46f1ab4274%7C1779806092%7C5184000%7CSat%2C+25-Jul-2026+14%3A34%3A52+GMT; session_tlb_tag=sttt%7C4%7CwtfK8qULZyVS9oxG8atCdP_________qJCgLP37Qtn8-2x2Fn4-r44MlEacjQ_WSVorbx0X3Ma0%3D; sid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; ssid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; PhoneResumeUidCacheV1=%7B%221322036781136620%22%3A%7B%22time%22%3A1779985580224%2C%22noClick%22%3A1%7D%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EzMzYlMkMlMjJjbGllbnRIZWlnaHQlMjIlM0ExMjI1JTJDJTIyd2lkdGglMjIlM0EzMzYlMkMlMjJoZWlnaHQlMjIlM0ExMjI1JTJDJTIyZGV2aWNlUGl4ZWxSYXRpbyUyMiUzQTElMkMlMjJ1c2VyQWdlbnQlMjIlM0ElMjJNb3ppbGxhJTJGNS4wJTIwKFdpbmRvd3MlMjBOVCUyMDEwLjAlM0IlMjBXaW42NCUzQiUyMHg2NCklMjBBcHBsZVdlYktpdCUyRjUzNy4zNiUyMChLSFRNTCUyQyUyMGxpa2UlMjBHZWNrbyklMjBDaHJvbWUlMkYxNDguMC4wLjAlMjBTYWZhcmklMkY1MzcuMzYlMjIlN0Q=; playRecommendGuideTagCount=14; totalRecommendGuideTagCount=14; vdg_s=1; strategyABtestKey=%221780157027.865%22; ttwid=1%7CBVENgFlNYMIYjDpoGEY0vnWr0ygD3C5l6jhdeLVN6PM%7C1780157027%7Ca08df086cbc8b7c0406f1c7adb6a0ec6ec50b908607c993a0a6cf352322a7914; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; is_support_rtm_web_ts=1; IsDouyinActive=true; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1920%2C%5C%22screen_height%5C%22%3A1080%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A20%2C%5C%22device_memory%5C%22%3A32%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A250%7D%22; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F0%2F1780213862158%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F1780213262159%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTThPK3grYUZVK0ZacGxYanBXdkVnVXlxUEhYQUNpZzg1bmdWeUlMQVhjdEVCYTRYb3FjblA4aGs5RmZnL280RGVOVkp1Z3FLNXVlYXFjNHdRNDR6cHM9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; odin_tt=ab08932313581785a7507e8b6c8d282b6aac6f669823fa1a3d71c250636d72080b64fe30a8853e9a007d535499cbaf74830bb7d2a2e2168545c9bfd661b955b1; biz_trace_id=e4fd1ded; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e582729277672715a646971273f2763646976602729277f6b5a666475273f2763646976602729276d6a6e5a6b6a716c273f2763646976602729276c6b6f5a7f6367273f27636469766027292771273f27353535353237363437353d3234272927676c715a75776a716a666a69273f2763646976602778; bit_env=SXlVGWoGE3Xyovq4BihJIuB_xp2dLeCrBEUdA4LuGMCRFSqB-09pOqNZl74JkAF98Hcsxwcx4dp9d8bnrNM8KhaL9x8xnTP7CuTQnpldf9SRhWRa6lKnamMHPAwFuZq3voj9eS63iuqihhUTN1H8Zkzuli6eDpqhhh0D-p7qoUUz22Y-cME06-FQKC7sP1clj1AR0HrOtLU5iikyl8D512k0Ez4qxS7Uzj_NSntXOUHbXTp015fn9l23D3yIHg32bOaKTF0ZsaCNL7ct0zaAN2KYBSWrDC7jOYaftrHI9alpz8x2flGiC6aXl4PhOe0RcqoX7kT877VMg91DrMfFSW7JClUy7Qo1TqQpETwK0kFUL5RmT8mV_lbDiMSl-y1gsq2Z9OdD2w3VbHzmCONU5gTyApvesHlBKNqTV5iKJck3ehZqhbL352uXg1AQCjE0c9U5u-zE0-OalE1Wj5RMsZaqeziTtDuxH2VjiulenrZ44NA_d0o9rU-CZEgW4cjr; gulu_source_res=eyJwX2luIjoiYzI2YmJhYzE0ZTUwZDg3M2I0OGE2ZmEwMGJiODE4NzA5MzQ3N2ZhODY1MmFkYmNjODJkZDcyOWQxOTJhZjhlNCJ9; passport_auth_mix_state=fbqgzb51hz99fc82xlz8u05bk9wyvvmskzy2jbo00sfds9ya; bd_ticket_guard_client_data_v2=eyJyZWVfcHVibGljX2tleSI6IkJNOE8reCthRlUrRlpwbFhqcFd2RWdVeXFQSFhBQ2lnODVuZ1Z5SUxBWGN0RUJhNFhvcWNuUDhoazlGZmcvbzREZU5WSnVncUs1dWVhcWM0d1E0NHpwcz0iLCJ0c19zaWduIjoidHMuMi45ZGM3NGU2MmIxMGRhZTZlMzM5YmE0OTdkZDVmZWZjMDhiNTQ0OWU2NmRmNDM3YWVkNTgyNTI0OWQ1NTc3ZWVmYzRmYmU4N2QyMzE5Y2YwNTMxODYyNGNlZGExNDkxMWNhNDA2ZGVkYmViZWRkYjJlMzBmY2U4ZDRmYTAyNTc1ZCIsInJlcV9jb250ZW50Ijoic2VjX3RzIiwicmVxX3NpZ24iOiJRWHYyQWZDdkhoSGxFSUlXekY3ckhEUERHaU1KbE9zbzJiaFYxc0FaeXlFPSIsInNlY190cyI6IiNmbExuTU5hRE5vY3A2Qk5mV1BOTGhJeGRPYnp0Z2tqeFlVWVBzR0NkMSt1V2lFL3lIMFZRYXYrL244VkUifQ%3D%3D";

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
            httpGet.addHeader("Cookie","enter_pc_once=1; UIFID_TEMP=1095a6dff7695ad7d7bcf6d11c9f5d2a106aea3524d1e5d99f3ea5d6bdd89617c861a1aa03c180952ac4e5bef9595dd232ba008055def4fca59c72abe69d18913ff2dc3927616320531db1c2e338d0626e8446a032c7f8abfc72ce24929f57daae2416ee8248c6c3d0c4f3fcf078c53f; hevc_supported=true; bd_ticket_guard_client_web_domain=2; SEARCH_UN_LOGIN_PV_CURR_DAY=%7B%22date%22%3A1777646100910%2C%22count%22%3A2%7D; passport_assist_user=CkGCU_VbvOc7IuGOEoLcTU_eMoWgdNP7aZaKOrcBe9SgHoxooWa0dD3XtGLTwbgKfkZMw2iE06ur6inSwHrK5Z6W4RpKCjwAAAAAAAAAAAAAUF6taAy31QjkrZz1n0ucQOxEWeAy2rDn5xmXSHGAb2QGc6i8-YlmxUvQpYFBwAzWCWoQl6eQDhiJr9ZUIAEiAQMaO7iE; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; uid_tt=a5ba895ae63c660003ab877ca3adbfc2; uid_tt_ss=a5ba895ae63c660003ab877ca3adbfc2; sid_tt=c2d7caf2a50b672552f68c46f1ab4274; sessionid=c2d7caf2a50b672552f68c46f1ab4274; sessionid_ss=c2d7caf2a50b672552f68c46f1ab4274; is_staff_user=false; has_biz_token=false; _bd_ticket_crypt_cookie=509139c2e70fc5127e03ec6c59dd249d; __security_mc_1_s_sdk_sign_data_key_web_protect=90625c83-4d10-aec1; __security_mc_1_s_sdk_cert_key=e7acd27b-489b-93aa; __security_mc_1_s_sdk_crypt_sdk=9a23399c-4670-8ef4; __security_server_data_status=1; login_time=1777646116821; SEARCH_RESULT_LIST_TYPE=%22single%22; passport_csrf_token=5d961138685766f9e6c143894c2cd4bd; passport_csrf_token_default=5d961138685766f9e6c143894c2cd4bd; is_dash_user=1; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; my_rd=2; SelfTabRedDotControl=%5B%7B%22id%22%3A%227630781479996983348%22%2C%22u%22%3A13%2C%22c%22%3A0%7D%2C%7B%22id%22%3A%227486823069055453210%22%2C%22u%22%3A35%2C%22c%22%3A35%7D%5D; publish_badge_show_info=%221%2C0%2C0%2C1779806085893%22; sid_guard=c2d7caf2a50b672552f68c46f1ab4274%7C1779806092%7C5184000%7CSat%2C+25-Jul-2026+14%3A34%3A52+GMT; session_tlb_tag=sttt%7C4%7CwtfK8qULZyVS9oxG8atCdP_________qJCgLP37Qtn8-2x2Fn4-r44MlEacjQ_WSVorbx0X3Ma0%3D; sid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; ssid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; PhoneResumeUidCacheV1=%7B%221322036781136620%22%3A%7B%22time%22%3A1779985580224%2C%22noClick%22%3A1%7D%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EzMzYlMkMlMjJjbGllbnRIZWlnaHQlMjIlM0ExMjI1JTJDJTIyd2lkdGglMjIlM0EzMzYlMkMlMjJoZWlnaHQlMjIlM0ExMjI1JTJDJTIyZGV2aWNlUGl4ZWxSYXRpbyUyMiUzQTElMkMlMjJ1c2VyQWdlbnQlMjIlM0ElMjJNb3ppbGxhJTJGNS4wJTIwKFdpbmRvd3MlMjBOVCUyMDEwLjAlM0IlMjBXaW42NCUzQiUyMHg2NCklMjBBcHBsZVdlYktpdCUyRjUzNy4zNiUyMChLSFRNTCUyQyUyMGxpa2UlMjBHZWNrbyklMjBDaHJvbWUlMkYxNDguMC4wLjAlMjBTYWZhcmklMkY1MzcuMzYlMjIlN0Q=; playRecommendGuideTagCount=14; totalRecommendGuideTagCount=14; vdg_s=1; strategyABtestKey=%221780157027.865%22; ttwid=1%7CBVENgFlNYMIYjDpoGEY0vnWr0ygD3C5l6jhdeLVN6PM%7C1780157027%7Ca08df086cbc8b7c0406f1c7adb6a0ec6ec50b908607c993a0a6cf352322a7914; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; is_support_rtm_web_ts=1; IsDouyinActive=true; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1920%2C%5C%22screen_height%5C%22%3A1080%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A20%2C%5C%22device_memory%5C%22%3A32%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A250%7D%22; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F0%2F1780213862158%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F1780213262159%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTThPK3grYUZVK0ZacGxYanBXdkVnVXlxUEhYQUNpZzg1bmdWeUlMQVhjdEVCYTRYb3FjblA4aGs5RmZnL280RGVOVkp1Z3FLNXVlYXFjNHdRNDR6cHM9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; odin_tt=ab08932313581785a7507e8b6c8d282b6aac6f669823fa1a3d71c250636d72080b64fe30a8853e9a007d535499cbaf74830bb7d2a2e2168545c9bfd661b955b1; biz_trace_id=e4fd1ded; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e582729277672715a646971273f2763646976602729277f6b5a666475273f2763646976602729276d6a6e5a6b6a716c273f2763646976602729276c6b6f5a7f6367273f27636469766027292771273f27353535353237363437353d3234272927676c715a75776a716a666a69273f2763646976602778; bit_env=SXlVGWoGE3Xyovq4BihJIuB_xp2dLeCrBEUdA4LuGMCRFSqB-09pOqNZl74JkAF98Hcsxwcx4dp9d8bnrNM8KhaL9x8xnTP7CuTQnpldf9SRhWRa6lKnamMHPAwFuZq3voj9eS63iuqihhUTN1H8Zkzuli6eDpqhhh0D-p7qoUUz22Y-cME06-FQKC7sP1clj1AR0HrOtLU5iikyl8D512k0Ez4qxS7Uzj_NSntXOUHbXTp015fn9l23D3yIHg32bOaKTF0ZsaCNL7ct0zaAN2KYBSWrDC7jOYaftrHI9alpz8x2flGiC6aXl4PhOe0RcqoX7kT877VMg91DrMfFSW7JClUy7Qo1TqQpETwK0kFUL5RmT8mV_lbDiMSl-y1gsq2Z9OdD2w3VbHzmCONU5gTyApvesHlBKNqTV5iKJck3ehZqhbL352uXg1AQCjE0c9U5u-zE0-OalE1Wj5RMsZaqeziTtDuxH2VjiulenrZ44NA_d0o9rU-CZEgW4cjr; gulu_source_res=eyJwX2luIjoiYzI2YmJhYzE0ZTUwZDg3M2I0OGE2ZmEwMGJiODE4NzA5MzQ3N2ZhODY1MmFkYmNjODJkZDcyOWQxOTJhZjhlNCJ9; passport_auth_mix_state=fbqgzb51hz99fc82xlz8u05bk9wyvvmskzy2jbo00sfds9ya; bd_ticket_guard_client_data_v2=eyJyZWVfcHVibGljX2tleSI6IkJNOE8reCthRlUrRlpwbFhqcFd2RWdVeXFQSFhBQ2lnODVuZ1Z5SUxBWGN0RUJhNFhvcWNuUDhoazlGZmcvbzREZU5WSnVncUs1dWVhcWM0d1E0NHpwcz0iLCJ0c19zaWduIjoidHMuMi45ZGM3NGU2MmIxMGRhZTZlMzM5YmE0OTdkZDVmZWZjMDhiNTQ0OWU2NmRmNDM3YWVkNTgyNTI0OWQ1NTc3ZWVmYzRmYmU4N2QyMzE5Y2YwNTMxODYyNGNlZGExNDkxMWNhNDA2ZGVkYmViZWRkYjJlMzBmY2U4ZDRmYTAyNTc1ZCIsInJlcV9jb250ZW50Ijoic2VjX3RzIiwicmVxX3NpZ24iOiJRWHYyQWZDdkhoSGxFSUlXekY3ckhEUERHaU1KbE9zbzJiaFYxc0FaeXlFPSIsInNlY190cyI6IiNmbExuTU5hRE5vY3A2Qk5mV1BOTGhJeGRPYnp0Z2tqeFlVWVBzR0NkMSt1V2lFL3lIMFZRYXYrL244VkUifQ%3D%3D");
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

    /**
     * 用户主页请求
     * @param url
     * @param param
     * @return
     */
    static int infosun = 0;
    public static String doUserInfoGet(String url, Map<String, String> param) {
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
            httpGet.addHeader("user-agent","Mozilla/5.0 ("+infosun);
            httpGet.addHeader("Cookie","douyin.com; device_web_cpu_core=2; device_web_memory_size=8; __ac_referer=__ac_blank; xg_device_score=5.493529411764706; store-region-src=uid; bd_ticket_guard_client_web_domain=2; live_use_vvc=%22false%22; post_dropdown_capcut_link=true; LOGIN_STATUS=1; UIFID_TEMP=96cd3b166f3029d7c1cc3f64582454ab8a83ff1f9e6d6689076dd47ef1dca5f8ab8b3dd3e27364f45f58ff857746aee5d5356e1bc33642d851b3220688cf9d42f2007d24b8679d521a5a338185d9f1469dae66a901b47bee0e8df8d7d1fc2198d8fc5b3893f1071b03b984655a3ab0fa; fpk1=U2FsdGVkX19VMprrlF188Gm7IjBIhUIL21xGRovuWvRNbVM8mcnTPfz1HFUXjR/TGHF0GVA+JDhzwdNka6cszw==; fpk2=10f9287deaf609ee36fb37783f2b89c0; __live_version__=%221.1.2.1736%22; UIFID=96cd3b166f3029d7c1cc3f64582454ab8a83ff1f9e6d6689076dd47ef1dca5f8ab8b3dd3e27364f45f58ff857746aee57764120d0ffaee19c63bee10b5a1798c859a871b596c886b7543046aa985286d5e3f8dd815d26f27afeb5445d5ab8164e5adf19d10a805801c1ec9920956ddf4f691b53691ad16c138cfab2fdd285a3f20ecd6bd41e146663d41df5e111181e27fb606b8e591f34922664a827d9709dd9338a8818ac14e6fc0aeb8338301d0e4c97e8ac65fd63e41db9ba504eb3eef4b; hevc_supported=true; SelfTabRedDotControl=%5B%5D; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; login_time=1734549230839; d_ticket=d8169e433d7a5a244f91afd6d6f3a4470485d; xgplayer_user_id=566711044893; uid_tt=f5ef53ad2368216fb5b3d292882ff867; uid_tt_ss=f5ef53ad2368216fb5b3d292882ff867; sid_tt=637a2a23a6f3be607e7fb708a5ed3b65; sessionid=637a2a23a6f3be607e7fb708a5ed3b65; sessionid_ss=637a2a23a6f3be607e7fb708a5ed3b65; is_staff_user=false; store-region=cn-zj; __security_mc_1_s_sdk_crypt_sdk=fc9846eb-48c1-85e5; __security_mc_1_s_sdk_cert_key=294726e3-464d-ba8d; __security_mc_1_s_sdk_sign_data_key_web_protect=cb81d487-43e2-9b59; passport_csrf_token=9e0c778e98a4380d2ace4d480ed5130f; passport_csrf_token_default=9e0c778e98a4380d2ace4d480ed5130f; sid_guard=637a2a23a6f3be607e7fb708a5ed3b65%7C1742962669%7C5184000%7CSun%2C+25-May-2025+04%3A17%3A49+GMT; sid_ucp_v1=1.0.0-KDQ0ZTNjZGQ1YmM5ZGRiMGJhOTQxMjJjZjNhNWI3YWIyN2U2Y2RkMmIKIQjs9eDlqsysAhDt_42_BhinDCAMMMGYq6EGOAdA9AdIBBoCbGYiIDYzN2EyYTIzYTZmM2JlNjA3ZTdmYjcwOGE1ZWQzYjY1; ssid_ucp_v1=1.0.0-KDQ0ZTNjZGQ1YmM5ZGRiMGJhOTQxMjJjZjNhNWI3YWIyN2U2Y2RkMmIKIQjs9eDlqsysAhDt_42_BhinDCAMMMGYq6EGOAdA9AdIBBoCbGYiIDYzN2EyYTIzYTZmM2JlNjA3ZTdmYjcwOGE1ZWQzYjY1; douyin.com; s_v_web_id=verify_m9jumvxt_Q1Ihl7ID_jZfb_4ndr_BTG9_9RVVYd3M4bPj; device_web_cpu_core=2; device_web_memory_size=8; dy_swidth=1440; dy_sheight=900; is_dash_user=1; publish_badge_show_info=%220%2C0%2C0%2C1744802970582%22; xg_device_score=5.493529411764706; SelectedFeedCache=3; strategyABtestKey=%221744822888.158%22; biz_trace_id=327c457a; WallpaperGuide=%7B%22showTime%22%3A0%2C%22closeTime%22%3A0%2C%22showCount%22%3A0%2C%22cursor1%22%3A16%2C%22cursor2%22%3A4%2C%22hoverTime%22%3A1744830711730%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EyOTglMkMlMjJjbGllbnRIZWlnaHQlMjIlM0E1MjQlMkMlMjJ3aWR0aCUyMiUzQTI5OCUyQyUyMmhlaWdodCUyMiUzQTUyNCUyQyUyMmRldmljZVBpeGVsUmF0aW8lMjIlM0EyJTJDJTIydXNlckFnZW50JTIyJTNBJTIyTW96aWxsYSUyRjUuMCUyMChNYWNpbnRvc2glM0IlMjBJbnRlbCUyME1hYyUyME9TJTIwWCUyMDEwXzE1XzcpJTIwQXBwbGVXZWJLaXQlMkY1MzcuMzYlMjAoS0hUTUwlMkMlMjBsaWtlJTIwR2Vja28pJTIwQ2hyb21lJTJGMTM1LjAuMC4wJTIwU2FmYXJpJTJGNTM3LjM2JTIyJTdE; ttwid=1%7CmEcRHKUaPhVpQOZEL60Q8CEAaXynWuiVoLDOs9G_B3w%7C1744832660%7C124f3e27569a166246a58599c0367548990b38b1d7361bdae763245d06f50c7f; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1744905600000%2F0%2F1744862987094%2F0%22; volume_info=%7B%22isUserMute%22%3Atrue%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.708%7D; xgplayer_device_id=27642593105; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1440%2C%5C%22screen_height%5C%22%3A900%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A2%2C%5C%22device_memory%5C%22%3A8%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A50%7D%22; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; __ac_nonce=068008782007dbe873efc; __ac_signature=_02B4Z6wo00f01H5d6LQAAIDAmV2.oayKtHR-fewAAHefX6mfAPZyZv8.WdiTteEYrG-eOUtq.BwLl8Y5.TW8BuolPCQUD30wO6roHWVDRMsj1oifmka0sNJNgoL71O1zLmY6.WxOEE8Hje0k1c; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1744905600000%2F0%2F1744865162942%2F0%22; home_can_add_dy_2_desktop=%221%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCSjYyd1grUHRVYlFyeW5wbHlMaVBXeGducTFrZjB4T0Y3ck5Od2xkNHNxOU9MZTV1djJDWTBUWlUzYUNnYldsTDJZam1wcDEyZ243N0hDQWdRVmhYWk09IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; odin_tt=c36a9284c534b2b83a914a9b0149077fbc2eb80e26e41bfde9da2103d321643c282054a5398ebcf3bfbb88e7436947e8f02e738b2f42671b25e3eaf91c8ed7df; IsDouyinActive=false; passport_fe_beating_status=false");
            infosun++;
            if(infosun>8000){
                infosun = 0;
            }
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
            httpGet.addHeader("Cookie", "enter_pc_once=1; UIFID_TEMP=1095a6dff7695ad7d7bcf6d11c9f5d2a106aea3524d1e5d99f3ea5d6bdd89617c861a1aa03c180952ac4e5bef9595dd232ba008055def4fca59c72abe69d18913ff2dc3927616320531db1c2e338d0626e8446a032c7f8abfc72ce24929f57daae2416ee8248c6c3d0c4f3fcf078c53f; hevc_supported=true; bd_ticket_guard_client_web_domain=2; SEARCH_UN_LOGIN_PV_CURR_DAY=%7B%22date%22%3A1777646100910%2C%22count%22%3A2%7D; passport_assist_user=CkGCU_VbvOc7IuGOEoLcTU_eMoWgdNP7aZaKOrcBe9SgHoxooWa0dD3XtGLTwbgKfkZMw2iE06ur6inSwHrK5Z6W4RpKCjwAAAAAAAAAAAAAUF6taAy31QjkrZz1n0ucQOxEWeAy2rDn5xmXSHGAb2QGc6i8-YlmxUvQpYFBwAzWCWoQl6eQDhiJr9ZUIAEiAQMaO7iE; n_mh=D2nnJOJ29GmzYkmWQp_FluHCsaz6YN5EZNEMrUC3ulI; uid_tt=a5ba895ae63c660003ab877ca3adbfc2; uid_tt_ss=a5ba895ae63c660003ab877ca3adbfc2; sid_tt=c2d7caf2a50b672552f68c46f1ab4274; sessionid=c2d7caf2a50b672552f68c46f1ab4274; sessionid_ss=c2d7caf2a50b672552f68c46f1ab4274; is_staff_user=false; has_biz_token=false; _bd_ticket_crypt_cookie=509139c2e70fc5127e03ec6c59dd249d; __security_mc_1_s_sdk_sign_data_key_web_protect=90625c83-4d10-aec1; __security_mc_1_s_sdk_cert_key=e7acd27b-489b-93aa; __security_mc_1_s_sdk_crypt_sdk=9a23399c-4670-8ef4; __security_server_data_status=1; login_time=1777646116821; SEARCH_RESULT_LIST_TYPE=%22single%22; passport_csrf_token=5d961138685766f9e6c143894c2cd4bd; passport_csrf_token_default=5d961138685766f9e6c143894c2cd4bd; is_dash_user=1; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; my_rd=2; SelfTabRedDotControl=%5B%7B%22id%22%3A%227630781479996983348%22%2C%22u%22%3A13%2C%22c%22%3A0%7D%2C%7B%22id%22%3A%227486823069055453210%22%2C%22u%22%3A35%2C%22c%22%3A35%7D%5D; publish_badge_show_info=%221%2C0%2C0%2C1779806085893%22; sid_guard=c2d7caf2a50b672552f68c46f1ab4274%7C1779806092%7C5184000%7CSat%2C+25-Jul-2026+14%3A34%3A52+GMT; session_tlb_tag=sttt%7C4%7CwtfK8qULZyVS9oxG8atCdP_________qJCgLP37Qtn8-2x2Fn4-r44MlEacjQ_WSVorbx0X3Ma0%3D; sid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; ssid_ucp_v1=1.0.0-KGQ1ZTAxOWFjOTA1NTZjZDllZTc3MGM3YTQ5MWUwNzYyZGE3YWY2MWMKIQjs9eDlqsysAhCM39bQBhjvMSAMMMGYq6EGOAdA9AdIBBoCaGwiIGMyZDdjYWYyYTUwYjY3MjU1MmY2OGM0NmYxYWI0Mjc0; PhoneResumeUidCacheV1=%7B%221322036781136620%22%3A%7B%22time%22%3A1779985580224%2C%22noClick%22%3A1%7D%7D; __druidClientInfo=JTdCJTIyY2xpZW50V2lkdGglMjIlM0EzMzYlMkMlMjJjbGllbnRIZWlnaHQlMjIlM0ExMjI1JTJDJTIyd2lkdGglMjIlM0EzMzYlMkMlMjJoZWlnaHQlMjIlM0ExMjI1JTJDJTIyZGV2aWNlUGl4ZWxSYXRpbyUyMiUzQTElMkMlMjJ1c2VyQWdlbnQlMjIlM0ElMjJNb3ppbGxhJTJGNS4wJTIwKFdpbmRvd3MlMjBOVCUyMDEwLjAlM0IlMjBXaW42NCUzQiUyMHg2NCklMjBBcHBsZVdlYktpdCUyRjUzNy4zNiUyMChLSFRNTCUyQyUyMGxpa2UlMjBHZWNrbyklMjBDaHJvbWUlMkYxNDguMC4wLjAlMjBTYWZhcmklMkY1MzcuMzYlMjIlN0Q=; playRecommendGuideTagCount=14; totalRecommendGuideTagCount=14; vdg_s=1; strategyABtestKey=%221780157027.865%22; ttwid=1%7CBVENgFlNYMIYjDpoGEY0vnWr0ygD3C5l6jhdeLVN6PM%7C1780157027%7Ca08df086cbc8b7c0406f1c7adb6a0ec6ec50b908607c993a0a6cf352322a7914; stream_player_status_params=%22%7B%5C%22is_auto_play%5C%22%3A0%2C%5C%22is_full_screen%5C%22%3A0%2C%5C%22is_full_webscreen%5C%22%3A0%2C%5C%22is_mute%5C%22%3A1%2C%5C%22is_speed%5C%22%3A1%2C%5C%22is_visible%5C%22%3A0%7D%22; is_support_rtm_web_ts=1; IsDouyinActive=true; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1920%2C%5C%22screen_height%5C%22%3A1080%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A20%2C%5C%22device_memory%5C%22%3A32%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A250%7D%22; FOLLOW_LIVE_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F0%2F1780213862158%22; FOLLOW_NUMBER_YELLOW_POINT_INFO=%22MS4wLjABAAAAFg6XjWeNn65Oz1ekq2ZWUvYoqPhI7rxX-vgow5wkj-cRXU46NPWthQ8N8Ua5MJU8%2F1780243200000%2F0%2F1780213262159%2F0%22; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCTThPK3grYUZVK0ZacGxYanBXdkVnVXlxUEhYQUNpZzg1bmdWeUlMQVhjdEVCYTRYb3FjblA4aGs5RmZnL280RGVOVkp1Z3FLNXVlYXFjNHdRNDR6cHM9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; odin_tt=ab08932313581785a7507e8b6c8d282b6aac6f669823fa1a3d71c250636d72080b64fe30a8853e9a007d535499cbaf74830bb7d2a2e2168545c9bfd661b955b1; biz_trace_id=e4fd1ded; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e582729277672715a646971273f2763646976602729277f6b5a666475273f2763646976602729276d6a6e5a6b6a716c273f2763646976602729276c6b6f5a7f6367273f27636469766027292771273f27353535353237363437353d3234272927676c715a75776a716a666a69273f2763646976602778; bit_env=SXlVGWoGE3Xyovq4BihJIuB_xp2dLeCrBEUdA4LuGMCRFSqB-09pOqNZl74JkAF98Hcsxwcx4dp9d8bnrNM8KhaL9x8xnTP7CuTQnpldf9SRhWRa6lKnamMHPAwFuZq3voj9eS63iuqihhUTN1H8Zkzuli6eDpqhhh0D-p7qoUUz22Y-cME06-FQKC7sP1clj1AR0HrOtLU5iikyl8D512k0Ez4qxS7Uzj_NSntXOUHbXTp015fn9l23D3yIHg32bOaKTF0ZsaCNL7ct0zaAN2KYBSWrDC7jOYaftrHI9alpz8x2flGiC6aXl4PhOe0RcqoX7kT877VMg91DrMfFSW7JClUy7Qo1TqQpETwK0kFUL5RmT8mV_lbDiMSl-y1gsq2Z9OdD2w3VbHzmCONU5gTyApvesHlBKNqTV5iKJck3ehZqhbL352uXg1AQCjE0c9U5u-zE0-OalE1Wj5RMsZaqeziTtDuxH2VjiulenrZ44NA_d0o9rU-CZEgW4cjr; gulu_source_res=eyJwX2luIjoiYzI2YmJhYzE0ZTUwZDg3M2I0OGE2ZmEwMGJiODE4NzA5MzQ3N2ZhODY1MmFkYmNjODJkZDcyOWQxOTJhZjhlNCJ9; passport_auth_mix_state=fbqgzb51hz99fc82xlz8u05bk9wyvvmskzy2jbo00sfds9ya; bd_ticket_guard_client_data_v2=eyJyZWVfcHVibGljX2tleSI6IkJNOE8reCthRlUrRlpwbFhqcFd2RWdVeXFQSFhBQ2lnODVuZ1Z5SUxBWGN0RUJhNFhvcWNuUDhoazlGZmcvbzREZU5WSnVncUs1dWVhcWM0d1E0NHpwcz0iLCJ0c19zaWduIjoidHMuMi45ZGM3NGU2MmIxMGRhZTZlMzM5YmE0OTdkZDVmZWZjMDhiNTQ0OWU2NmRmNDM3YWVkNTgyNTI0OWQ1NTc3ZWVmYzRmYmU4N2QyMzE5Y2YwNTMxODYyNGNlZGExNDkxMWNhNDA2ZGVkYmViZWRkYjJlMzBmY2U4ZDRmYTAyNTc1ZCIsInJlcV9jb250ZW50Ijoic2VjX3RzIiwicmVxX3NpZ24iOiJRWHYyQWZDdkhoSGxFSUlXekY3ckhEUERHaU1KbE9zbzJiaFYxc0FaeXlFPSIsInNlY190cyI6IiNmbExuTU5hRE5vY3A2Qk5mV1BOTGhJeGRPYnp0Z2tqeFlVWVBzR0NkMSt1V2lFL3lIMFZRYXYrL244VkUifQ%3D%3D");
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

    public static String doAuthorInfoGet(String secUserId,String url, Map<String, String> param) {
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
            httpGet.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
            httpGet.addHeader("referer","https://www.douyin.com/user/"+secUserId+"?from_tab_name=main");
//            Header[] cookies = httpGet.getHeaders("Cookie");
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
//            httpGet.addHeader("X-S",xs);
            httpGet.addHeader("user-agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/135.0.0.0 Safari/537.36");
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

    /**
     * 发送post请求
     *
     * @param url   请求URL
     * @param param 请求参数 key:value
     * @return
     */
    public static String doPost(String url, JSONObject param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            // 创建Http Post请求
            HttpPost httpPost = new HttpPost(url);
            // 创建参数列表
//            if (param != null) {
//                List<NameValuePair> paramList = new ArrayList<>();
//                for (String key : param.keySet()) {
//                    paramList.add(new BasicNameValuePair(key, param.get(key)));
//                }
//                // 模拟表单
//                UrlEncodedFormEntity entity = new UrlEncodedFormEntity(paramList);
//                httpPost.setEntity(entity);
//            }

//请求参数转JOSN字符串
            StringEntity entity = new StringEntity(param.toString(), "UTF-8");
            entity.setContentType("application/json");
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


    // 表格
    public static String doFromPost(String url, Map<String,String> param) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String resultString = "";
        try {
            // 创建Http Post请求
            HttpPost httpPost = new HttpPost(url);
            // 创建参数列表
            if (param != null) {
                List<NameValuePair> paramList = new ArrayList<>();
                for (String key : param.keySet()) {
                    paramList.add(new BasicNameValuePair(key, param.get(key)));
                }
                // 模拟表单
                UrlEncodedFormEntity entity = new UrlEncodedFormEntity(paramList);
                httpPost.setEntity(entity);
            }

//请求参数转JOSN字符串
//            StringEntity entity = new StringEntity(param.toString(), "UTF-8");
//            entity.setContentType("application/json");
//            httpPost.setEntity(entity);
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
            String xs = XiaoHongUtil.getAwemeInfoXs(json);
            String xsCommon = XiaoHongUtil.getAwemeInfoXsCommon(xs);
            httpPost.addHeader("X-S",JSONObject.parseObject(xs).getString("X-s"));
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


    public static String doTestMsgGet(String url) {
        // 创建Httpclient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        String resultString = "";
        CloseableHttpResponse response = null;
        try {
            // 创建uri
            URIBuilder builder = new URIBuilder(url);

            URI uri = builder.build();
            uri = URI.create(uri.toString().replace("%2B","+").replace("%3D","="));
            // 创建http GET请求
            HttpGet httpGet = new HttpGet(uri);
            // 添加请求头
            httpGet.addHeader("Cookie","douyin.com; device_web_cpu_core=4; device_web_memory_size=8; ttwid=1%7C6uAdyu4B05AW9TsH3e6LEuCvol7s-j6GsYQmayzWOL0%7C1729844781%7Cb5f6c4705e531c13d1afb8d857f5a65b4709075fe6b880bfc1f76a81553e9cf8; UIFID_TEMP=63dd93172fb5fdaa8078f33ae0ba1106c8e3f1f870eecbc4b54b497d452c3517d81c90f113b98fd080fbf3399f436849024175acf254ef308becc67597a88bac1becf8ac15a8596a1970c2ec29db5eddc5b58e045fcaaee2e498e26110ec074125ad9ac3ec3a4f72faf36b7740f7279c; s_v_web_id=verify_m2ogx6im_Sg3SHpuw_FHNg_4RNd_8DHp_mlmDNyFbo0CT; hevc_supported=true; dy_swidth=1440; dy_sheight=900; strategyABtestKey=%221729844785.978%22; fpk1=U2FsdGVkX1+hcKjTNew1lck6M7/DLwpBche+t0KcxTmthIzx9ftwjFQMmvLFEXKdE0mkTH8oxhSOZ3AB2XKvxw==; fpk2=09993ab868f470cf24e26fa4f9439d9e; passport_csrf_token=7afd08eb37b572db380c04576c16d284; passport_csrf_token_default=7afd08eb37b572db380c04576c16d284; bd_ticket_guard_client_web_domain=2; UIFID=63dd93172fb5fdaa8078f33ae0ba1106c8e3f1f870eecbc4b54b497d452c3517d81c90f113b98fd080fbf3399f436849024175acf254ef308becc67597a88bac390fb6fc1007fe47fd4217d6af16ac6e880a31cc041d93bfeb55cd510be9b67bad25decd43a174066c3a76be2c7c64adfc6099d4127c4464b8ea3595448ae929917eb8a25ed510dd677d516087ad4713a53ce5fd3aa1f45572daa674f8afdd02446d48a5c5570b2159849919b1ee286d1c64d0f982daab2bfa2994246d10fd9b; FORCE_LOGIN=%7B%22videoConsumedRemainSeconds%22%3A180%7D; SEARCH_RESULT_LIST_TYPE=%22single%22; odin_tt=fd9e97e0aa47e2ac5348c51a17367bc787b5707a6855cae791d9227445788c2de9451add60e3454761ee6a9671673e56ff32a863887d1a1eafec4855a2e5a9c88d60c6bc450ccb786b52bbab161bc61a; download_guide=%223%2F20241025%2F0%22; volume_info=%7B%22isUserMute%22%3Afalse%2C%22isMute%22%3Atrue%2C%22volume%22%3A0.5%7D; stream_recommend_feed_params=%22%7B%5C%22cookie_enabled%5C%22%3Atrue%2C%5C%22screen_width%5C%22%3A1440%2C%5C%22screen_height%5C%22%3A900%2C%5C%22browser_online%5C%22%3Atrue%2C%5C%22cpu_core_num%5C%22%3A4%2C%5C%22device_memory%5C%22%3A8%2C%5C%22downlink%5C%22%3A10%2C%5C%22effective_type%5C%22%3A%5C%224g%5C%22%2C%5C%22round_trip_time%5C%22%3A50%7D%22; pwa2=%220%7C0%7C3%7C0%22; __ac_nonce=0671b61ea008b79aac5ec; __ac_signature=_02B4Z6wo00f01EqR4jAAAIDArZG1JSyQzgBKseaAAHXG92; csrf_session_id=18bef90c9ad7e02ab60cf0f357d2a437; bd_ticket_guard_client_data=eyJiZC10aWNrZXQtZ3VhcmQtdmVyc2lvbiI6MiwiYmQtdGlja2V0LWd1YXJkLWl0ZXJhdGlvbi12ZXJzaW9uIjoxLCJiZC10aWNrZXQtZ3VhcmQtcmVlLXB1YmxpYy1rZXkiOiJCR2tDNmtRMnYwS2NicnV6UEpNN3FBRnRJYjVxcU4rTkJrcEJodFZ4UFA0cEJFSmR5YWhmOTFTb2RZckRYZ2Y4bkdlalNmV1RVenhleHV4a2hJb1BEcjg9IiwiYmQtdGlja2V0LWd1YXJkLXdlYi12ZXJzaW9uIjoyfQ%3D%3D; home_can_add_dy_2_desktop=%221%22; biz_trace_id=990cd102; sdk_source_info=7e276470716a68645a606960273f276364697660272927676c715a6d6069756077273f276364697660272927666d776a68605a607d71606b766c6a6b5a7666776c7571273f275e58272927666a6b766a69605a696c6061273f27636469766027292762696a6764695a7364776c6467696076273f275e5827292771273f273d3334313c3232313d3c3732342778; bit_env=NjLHwn27W_xJBXitFcLVbqdiupPsio8NBY4cJ270nemZT_5ePPjzOg27XrHcZBEOo3XRvHIGc-TgFAaOYuacNkwoGppf_og7weaM4JpNyUfVMmSYseI-Ma1LxtGXil_H5UZWVZaGQQZJPbe037FW_4nT53aXOOQQQ95cIkCgQMehH7I-WJgn15e9T6_wTpqxSGG_eO4vvZ5Z3winLyYZG3ukRX6tuD3T1l88E41_n3_T7-jANXf7svTOcwUMLaaNvY2pjDc8sVMbbenJbaxVf-gOFQF1lpCwzvBhKdQ3bTlkflKRLXa2nUiVkWgFs6ZMk5r7VGmZC1cc-6w7abGWkfANa4flahhdMH11gSAPA1zhvW85YwZ0VCZFM2nShYhenyjtXbCWCGqkeZM8ElSIHJk7ZuUXrMcocRsb3S0aSqpKxrrqy00FWfx89cxAKKKU7epCnJ4NTuwN9m2JK86bEYb6KmCh-6Rb3_MQQ6C8OaTyigpkNty2ffLR_vMOefcrIt1PJTLlFi7imC8MySsn2d2TY37tYcDJIYGL_ClZKbs%3D; gulu_source_res=eyJwX2luIjoiYWY2NWI4MGQwNGUwNDZjMWRiYTg1NGE0MGNkY2FhZTMxMTU0ZDAwNDZhNGEzYmE4OWZmM2I1OWJkMzVjNWM4YyJ9; passport_auth_mix_state=hn94i1x0fbfryv2ujfim22ecr7gtywypsra3i40zlaud2iin; IsDouyinActive=false");
            httpGet.addHeader("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36");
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
}


