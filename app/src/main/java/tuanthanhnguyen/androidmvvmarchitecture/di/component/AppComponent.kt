/*
 * Copyright (C) 2017 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// Tuan Thanh Nguyen modified this file.

package tuanthanhnguyen.androidmvvmarchitecture.di.component

import android.app.Application
import dagger.BindsInstance
import dagger.Component
import dagger.android.AndroidInjector
import dagger.android.support.AndroidSupportInjectionModule
import tuanthanhnguyen.androidmvvmarchitecture.AndroidMVVMArchitectureApp
import tuanthanhnguyen.androidmvvmarchitecture.di.module.main.MainActivityModule
import tuanthanhnguyen.androidmvvmarchitecture.di.module.AppModule
import tuanthanhnguyen.androidmvvmarchitecture.di.module.DatabaseModule
import tuanthanhnguyen.androidmvvmarchitecture.di.module.NetworkModule
import tuanthanhnguyen.androidmvvmarchitecture.di.module.ViewModelModule
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AndroidSupportInjectionModule::class,
        AppModule::class,
        NetworkModule::class,
        DatabaseModule::class,
        ViewModelModule::class,
        MainActivityModule::class]
)
interface AppComponent : AndroidInjector<AndroidMVVMArchitectureApp> {

    @Component.Builder
    interface Builder {

        @BindsInstance
        fun application(application: Application): Builder

        fun build(): AppComponent
    }

    override fun inject(androidMVVMArchitectureApp: AndroidMVVMArchitectureApp)
}